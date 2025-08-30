package com.append.expense_tracker.user_balance.service;

import com.append.expense_tracker.user_balance.dto.UserMonthBalanceCreditedDTO;
import com.append.expense_tracker.user_balance.entity.UserMonthBalanceCredited;
import com.append.expense_tracker.user_balance.repository.UserMonthBalanceCreditedRepository;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserMonthBalanceCreditedServiceImpl implements UserMonthBalanceCreditedService {

	@Autowired
	private UserMonthBalanceCreditedRepository repository;
	
	ModelMapper mapper = new ModelMapper();

	@Override
	public UserMonthBalanceCreditedDTO save(UserMonthBalanceCreditedDTO dto) {
		UserMonthBalanceCredited entity = mapToEntity(dto);
		return mapToDto(repository.save(entity));
	}

	@Override
	public Optional<UserMonthBalanceCreditedDTO> findById(Long id) {
		return repository.findById(id).map(this::mapToDto);
	}

	@Override
	public List<UserMonthBalanceCreditedDTO> findAll() {
		return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
	}

	@Override
	public void deleteById(Long id) {
		repository.deleteById(id);
	}

	private UserMonthBalanceCreditedDTO mapToDto(UserMonthBalanceCredited entity) {
		return mapper.map(entity, UserMonthBalanceCreditedDTO.class);
	}

	private UserMonthBalanceCredited mapToEntity(UserMonthBalanceCreditedDTO dto) {
	
		return mapper.map(dto, UserMonthBalanceCredited.class);
	}
}
