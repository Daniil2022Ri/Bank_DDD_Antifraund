package mapers;

import dto.SuspiciousAccountTransferDto;
import dto.SuspiciousCardTransferDto;
import dto.SuspiciousPhoneTransferDto;
import model.SuspiciousAccountTransfer;
import model.SuspiciousCardTransfer;
import model.SuspiciousPhoneTransfer;
import org.springframework.stereotype.Service;

@Service
public class SuspiciousTransferMapper {

//======= Account Entity => Dto ======
    public SuspiciousAccountTransferDto mappingToDtoSuspiciousAccount(SuspiciousAccountTransfer AccountModel){
        SuspiciousAccountTransferDto AccountSuspiciousDto = new SuspiciousAccountTransferDto();
        AccountSuspiciousDto.setId(AccountModel.getId());
        AccountSuspiciousDto.setSuspiciousReason(AccountModel.getSuspiciousReason());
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

//======= Card Entity => Dto ======
    public SuspiciousCardTransferDto mappingToDtoSuspiciousCard(SuspiciousCardTransfer cardModel){
        SuspiciousCardTransferDto cardSuspiciousDto = new SuspiciousCardTransferDto();
        cardSuspiciousDto.setId(cardModel.getId());
        cardSuspiciousDto.setSuspicious(cardModel.isSuspicious());
        cardSuspiciousDto.setBlocked(cardModel.isCardBlocked());
        cardSuspiciousDto.setSuspiciousReason(cardModel.getSuspiciousReason());
        cardSuspiciousDto.setBlockedReason(cardModel.getBlockedReason());
        return cardSuspiciousDto;
    }

//====== Dto => Account =====
    public SuspiciousAccountTransfer mappingToEntitySuspiciousAccount(SuspiciousAccountTransferDto AccountDto){
        SuspiciousAccountTransfer AccountEntitySuspicious =  new SuspiciousAccountTransfer();
        AccountEntitySuspicious.setId(AccountDto.getId());
        AccountEntitySuspicious.setSuspiciousReason(AccountDto.getSuspiciousReason());
        AccountEntitySuspicious.setBlokedReason(AccountDto.getBlockedReason());
        return AccountEntitySuspicious;
    }

//====== Dto => Phone =====
    public SuspiciousPhoneTransfer mappingToEntitySuspiciousPhone(SuspiciousPhoneTransferDto PhoneDto){
        SuspiciousPhoneTransfer PhoneEntitySuspicious = new SuspiciousPhoneTransfer();
        PhoneEntitySuspicious.setId(PhoneDto.getId());
        PhoneEntitySuspicious.setSuspiciousReason(PhoneDto.getBlokedReason());
        PhoneEntitySuspicious.setBlockedReason(PhoneDto.getBlokedReason());
        return PhoneEntitySuspicious;
    }

//====== Dto => Card =====
    public SuspiciousCardTransfer mappingToEntitySuspiciousCard(SuspiciousCardTransferDto cardDto){
        SuspiciousCardTransfer cardEntitySuspicious = new SuspiciousCardTransfer();
        cardEntitySuspicious.setId(cardDto.getId());
        cardEntitySuspicious.setSuspicious(cardDto.isSuspicious());
        cardEntitySuspicious.setCardBlocked(cardDto.isBlocked());
        cardEntitySuspicious.setSuspiciousReason(cardDto.getSuspiciousReason());
        cardEntitySuspicious.setBlockedReason(cardDto.getBlockedReason());
        return cardEntitySuspicious;
    }

}
