package br.com.zenon.fraud.domain.mapper;

import br.com.zenon.fraud.domain.exception.MappingException;

@FunctionalInterface
public interface Mapper<I, O> {

	O map(I input) throws MappingException;
}
