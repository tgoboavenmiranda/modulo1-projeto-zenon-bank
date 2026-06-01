package br.com.zenon.fraud.port.in;

import br.com.zenon.fraud.domain.model.ReportResult;

public interface TransactionReportInPort {

	ReportResult generate(int limit);
}
