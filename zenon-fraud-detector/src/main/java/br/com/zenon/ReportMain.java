package br.com.zenon;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.logging.Logger;

import br.com.zenon.fraud.adapter.file.FileNIOReaderAdapter;
import br.com.zenon.fraud.adapter.mapper.TransactionMapper;
import br.com.zenon.fraud.domain.mapper.Mapper;
import br.com.zenon.fraud.domain.model.ReportResult;
import br.com.zenon.fraud.domain.model.SupportedLocale;
import br.com.zenon.fraud.domain.model.Transaction;
import br.com.zenon.fraud.domain.utility.ResourceBundleUtility;
import br.com.zenon.fraud.port.in.TransactionReportInPort;
import br.com.zenon.fraud.port.out.DataReaderOutPort;
import br.com.zenon.fraud.usecase.TransactionReport;

public class ReportMain {

	private static final int UNLIMITED = -1;
	private static final Logger LOG = Logger.getLogger(ReportMain.class.getName());

	static void main(String[] args) {
		TransactionReportInPort report = createTransactionReport();
		SupportedLocale supportedLocale = SupportedLocale.from(args.length > 0 ? args[0] : null);
		Locale locale = supportedLocale.getLocale();
		NumberFormat integerFormat = NumberFormat.getIntegerInstance();
		NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(locale);

		ReportResult reportResult = report.generate(UNLIMITED);

		String totalLinesLabel = ResourceBundleUtility.getMessage("report.label.total_lines", locale);
		String totalFraudsLabel = ResourceBundleUtility.getMessage("report.label.total_frauds", locale);
		String totalAmountLabel = ResourceBundleUtility.getMessage("report.label.total_value", locale);

		LOG.info("""
				%s: %s
				%s: %s
				%s: %s
				""".formatted(totalLinesLabel, integerFormat.format(reportResult.lines()), totalFraudsLabel,
				integerFormat.format(reportResult.frauds()), totalAmountLabel,
				currencyFormat.format(reportResult.total())));
	}

	private static TransactionReportInPort createTransactionReport() {
		final Mapper<String[], Transaction> mapper = new TransactionMapper();
		final DataReaderOutPort<String[]> reader = new FileNIOReaderAdapter(
				"data/PS_20174392719_1491204439457_log.csv");
		return new TransactionReport(reader, mapper);
	}
}
