package mapers;

import dto.SuspiciousAccountTransferDto;
import dto.SuspiciousCardTransferDto;
import dto.SuspiciousPhoneTransferDto;
import model.SuspiciousAccountTransfer;
import model.SuspiciousPhoneTransfer;
import org.springframework.stereotype.Service;

@Service
public class SuspiciousTransferMapper {
//======= Account Entity => Dto ======
    public SuspiciousAccountTransferDto mappingToDtoSuspiciousAccount(SuspiciousAccountTransfer AccountModel){
        SuspiciousAccountTransferDto AccountSuspiciousDto = new SuspiciousAccountTransferDto();
        AccountSuspiciousDto.setId(AccountModel.getId());
        AccountSuspiciousDto.setSuspicious_reason(AccountModel.getSuspiciousReason());
        AccountSuspiciousDto.setBlockedReason(AccountModel.getBlokedReason());

        return AccountSuspiciousDto;
    }

//======= Phone Entity => Dto ======
    public SuspiciousPhoneTransferDto mappingToDtoSuspiciousPhone(SuspiciousPhoneTransfer PhoneModel){
        SuspiciousPhoneTransferDto PhoneSuspiciousDto = new SuspiciousPhoneTransferDto();
        PhoneSuspiciousDto.setId(PhoneModel.getId());
        PhoneSuspiciousDto.setBlokedReason(PhoneModel.getBlockedReason());
        return PhoneSuspiciousDto;
    }

//======= Phone Entity => Dto ======
    public SuspiciousCardTransferDto mappingToDtoSuspiciousCard(SuspiciousCardTransferDto CardModel){
        SuspiciousCardTransferDto CardSuspiciousDto = new SuspiciousCardTransferDto();
        CardSuspiciousDto.setId(CardModel.getId());
        CardSuspiciousDto.setSuspiciousReason(CardModel.getSuspiciousReason());
        CardSuspiciousDto.setBlockedReason(CardModel.getBlockedReason());
        return CardSuspiciousDto;
    }
}
