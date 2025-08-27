package net.javaguidelines.banking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Data
@AllArgsConstructor

public class AccountDto {
	private Long id;
	private String accountHolderName;
	private double balance;
}
