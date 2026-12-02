package com.traffsys.util;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;


@Slf4j
@Component
public class MapperUtil {
	@Autowired
	private ModelMapper modelMapper;

	/** CONVERT LIST OF ENTITY TO LIST OF DTO OR LIST OF DTO TO LIST OF ENTITY **/
	public <S, T> List<T> mapList(List<S> source, Class<T> targetClass) {
		try {
			return source.parallelStream().map(element -> modelMapper.map(element, targetClass))
					.collect(Collectors.toList());
		} catch (Exception e) {
			log.error("Error while converting list of ENTITY to list of DTO", e);
			throw e;
		}
	}

	/** CONVERT ENTITY TO DTO OR DTO TO ENTITY **/
	public <S, T> T mapObject(S source, Class<T> targetClass) {
		return modelMapper.map(source, targetClass);
	}

	/** CONVERT ANY CLASS TO JSON STRING **/
	public String toJsonString(Object source) {
		if (source == null)
			return "Can't convert Object into JSON because Object is NULL !";
		try {
			JsonMapper mapper = JsonMapper.builder().enable(SerializationFeature.INDENT_OUTPUT).build();
			return mapper.writeValueAsString(source);
		} catch (JacksonException e) {
			return "EXCEPTION: Can't convert Object into JSON because :- " + e.getMessage();
		}
	}

	/** CONVERT JSONARRAY/JSONOBJECT STRING TO CLASS **/
	public <S, T> Object convertStringToObject(String jsonString, Class<T> targetClass) {
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			if (jsonString.trim().startsWith("[")) {
				// Handle JSON array (list of objects)
				return objectMapper.readValue(jsonString,
						objectMapper.getTypeFactory().constructCollectionType(List.class, targetClass));
			} else {
				// Handle JSON object
				return objectMapper.readValue(jsonString, targetClass);
			}
		} catch (Exception e) {
			log.error("ERROR: while converting json string to Entity:-", e);
			return null;
		}
	}
}
