package br.com.zenon.fraud.domain.mapper;

@FunctionalInterface
public interface Mapper<I, O> {

	O map(I input);
}
