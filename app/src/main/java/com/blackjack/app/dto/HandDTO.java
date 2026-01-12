package com.blackjack.app.dto;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@Getter
@Setter
public class HandDTO {
    private ArrayList<CardDTO> handDTO;
}
