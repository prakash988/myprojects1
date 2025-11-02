package com.bcpraha.prj.psafs.bl.core.extsys.bko;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportProvider;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcExternalDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingProviderEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.healthmarketscience.jackcess.Database;
import com.healthmarketscience.jackcess.Table;

/**
 * <p>
 * Title: {@link BCcExternalBkoExportProvider}
 * </p>
 * <p>
 * Description: External BKO export provider implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 12. 2. 2014 12:26:55
 */
@Service
public class BCcExternalBkoExportProvider extends BCcExternalCommonExportProvider implements BCiExternalBkoExportProvider {

	private static final int IDENT_ADDITION_CONSTANT = 12000000;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public int exportCustomerBatch(List<BCcDataId> aCustomerIdBuffer, Database aDb, BCcDataId aExternalSystemId) throws IOException {

		int entryCount = 0;

		// Fetch the tables that are going to be filled
		Table kundeNum = aDb.getTable("Kunde_Num");
		Table kundeKontakt = aDb.getTable("Kunde_Kontakt");
		Table kundeHaendlerKontakt = aDb.getTable("Kunde_Haendler_Kontakt");
		Table kunde = aDb.getTable("Kunde");
		Table person = aDb.getTable("Person");
		Table fuhrparkProfil = aDb.getTable("Fuhrpark_Profil");
		Table konitions = aDb.getTable("Konditions");

		for (BCcDataId customerId : aCustomerIdBuffer) {

			BCcCustomerEO customerEO = getDaoManager().getCustomerDAO().getCustomer(customerId, LockMode.NONE);
			BCcExternalSystemEO externalSystemEO = getDaoManager().getExternalSystemDAO().getExternalSystem(aExternalSystemId);

			BCnCustomerType customerType = customerEO.getCustomerType();
			if (BCnCustomerType.FORMER_PROSPECTIVE_CUSTOMER.equals(customerType)) {
				continue;
			}
			else if (BCnCustomerType.PROSPECTIVE_CUSTOMER.equals(customerType)) {
				Collection<BCcCustomerContractEO> customerContractCollection = customerEO.getCustomerContractCollection();
				if (customerContractCollection == null || customerContractCollection.isEmpty()) {
					continue;
				}
			}

			addKundeNumRow(kundeNum, customerEO, externalSystemEO);
			addKundeHaendlerKontaktRow(kundeHaendlerKontakt, customerEO, externalSystemEO);
			addKundeRow(kunde, customerEO, externalSystemEO);
			addFuhrpatkProfilRow(fuhrparkProfil, customerEO, externalSystemEO);

			entryCount += 4;

			List<BCcCustomerPersonEO> customerPersonList = new ArrayList<>(customerEO.getCustomerPersonCollection());
			customerPersonList.sort((aO1, aO2) -> {
				if (aO1.isMain() && !aO2.isMain()) {
					return -1;
				}
				else if (!aO1.isMain() && aO2.isMain()) {
					return 1;
				}
				else {
					return 0;
				}
			});

			int i = 1;
			for (BCcCustomerPersonEO customerPersonEO : customerPersonList) {
				addPersonRow(person, customerPersonEO, externalSystemEO);
				addKundeKontaktRow(kundeKontakt, i, customerEO, customerPersonEO, externalSystemEO);
				i++;
				entryCount += 2;
			}

			BCcCustomerContractEO customerContractEO = customerEO.getLastCustomerContract();
			if (customerContractEO != null) {
				BCcCustomerContractPeriodEO lastCustomerContractPeriodEO = customerContractEO.getLastCustomerContractPeriod();
				if (lastCustomerContractPeriodEO != null) {
					Collection<BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusCollection = lastCustomerContractPeriodEO.getCustomerContractCarModelBonusCollection();
					for (BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO : customerContractCarModelBonusCollection) {
						addKonditionsRow(konitions, customerEO, customerContractEO, customerContractCarModelBonusEO, externalSystemEO);
						entryCount += 1;
					}
				}
			}
		}

		return entryCount;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public int exportDealerBatch(List<BCcDataId> aDealerIdBuffer, Database aDb, BCcDataId aExternalSystemId) throws IOException {

		int entryCount = 0;

		// Fetch the tables that are going to be filled
		Table person = aDb.getTable("Person");
		Table heandlerKontakt = aDb.getTable("Haendler_Kontakt");

		for (BCcDataId dealerId : aDealerIdBuffer) {

			BCcDealerEO dealerEO = getDaoManager().getDealerDAO().getDealer(dealerId, LockMode.NONE);
			BCcExternalSystemEO externalSystemEO = getDaoManager().getExternalSystemDAO().getExternalSystem(aExternalSystemId);

			if (!dealerEO.isActive()) {
				continue;
			}

			int i = 1;

			Collection<BCcDealerPersonEO> dealerPersonCollection = dealerEO.getDealerPersonCollection();
			for (BCcDealerPersonEO dealerPersonEO : dealerPersonCollection) {
				addPersonRow(person, dealerPersonEO, externalSystemEO);
				addHaendlerKontaktRow(heandlerKontakt, i, dealerEO, dealerPersonEO, externalSystemEO);
				i++;
				entryCount += 2;
			}

		}

		return entryCount;
	}

	private String resolveExternalIdent(BCcCustomerEO aCustomerEO, BCcExternalSystemEO aExternalSystemEO) {

		BCcExternalCustomerEO externalCustomerEO = null;
		Collection<BCcExternalCustomerEO> externalCustomerCollection = aCustomerEO.getExternalCustomerCollection();
		for (BCcExternalCustomerEO ecEO : externalCustomerCollection) {
			if (BCsObjectUtils.objectsEqual(aExternalSystemEO, ecEO.getExternalSystem())) {
				externalCustomerEO = ecEO;
				break;
			}
		}

		if (externalCustomerEO == null) {

			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

			int ident = Integer.parseInt(String.valueOf(BCcEntityDependentDataId.resolveDataIdValue(aCustomerEO.getCustomerId())))
					+ IDENT_ADDITION_CONSTANT;

			BCcExternalCustomerEO ecEO = customerDAO.findExternalCustomer(aExternalSystemEO.getExternalSystemId(), String.valueOf(ident));
			while (ecEO != null) {
				ident++;
				ecEO = customerDAO.findExternalCustomer(aExternalSystemEO.getExternalSystemId(), String.valueOf(ident));
			}

			externalCustomerEO = new BCcExternalCustomerEO();
			externalCustomerEO.setCustomer(aCustomerEO);
			externalCustomerEO.setExternalSystem(aExternalSystemEO);
			externalCustomerEO.setExternalCustomerIdent(String.valueOf(ident));

			externalCustomerEO = customerDAO.insertExternalCustomer(externalCustomerEO);
			externalCustomerCollection.add(externalCustomerEO);

			customerDAO.flush();
		}

		return externalCustomerEO.getExternalCustomerIdent();
	}

	private String resolveExternalIdent(BCcCustomerPersonEO aCustomerPersonEO, BCcExternalSystemEO aExternalSystemEO) {

		BCcExternalCustomerPersonEO externalCustomerPersonEO = null;
		Collection<BCcExternalCustomerPersonEO> externalCustomerPersonCollection = aCustomerPersonEO.getExternalCustomerPersonCollection();
		for (BCcExternalCustomerPersonEO ecpEO : externalCustomerPersonCollection) {
			if (BCsObjectUtils.objectsEqual(aExternalSystemEO, ecpEO.getExternalSystem())) {
				externalCustomerPersonEO = ecpEO;
				break;
			}
		}

		if (externalCustomerPersonEO == null) {

			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

			int ident = Integer.parseInt(String.valueOf(BCcEntityDependentDataId.resolveDataIdValue(aCustomerPersonEO.getCustomerPersonId())))
					+ IDENT_ADDITION_CONSTANT;

			BCcExternalCustomerPersonEO ecpEO = customerDAO.findExternalCustomerPerson(
					aExternalSystemEO.getExternalSystemId(),
					String.valueOf(ident));
			while (ecpEO != null) {
				ident++;
				ecpEO = customerDAO.findExternalCustomerPerson(aExternalSystemEO.getExternalSystemId(), String.valueOf(ident));
			}

			externalCustomerPersonEO = new BCcExternalCustomerPersonEO();
			externalCustomerPersonEO.setCustomerPerson(aCustomerPersonEO);
			externalCustomerPersonEO.setExternalSystem(aExternalSystemEO);
			externalCustomerPersonEO.setExternalCustomerPersonIdent(String.valueOf(ident));

			externalCustomerPersonEO = customerDAO.insertExternalCustomerPerson(externalCustomerPersonEO);
			externalCustomerPersonCollection.add(externalCustomerPersonEO);

			customerDAO.flush();
		}

		return externalCustomerPersonEO.getExternalCustomerPersonIdent();
	}

	private String resolveExternalIdent(BCcDealerPersonEO aDealerPersonEO, BCcExternalSystemEO aExternalSystemEO) {

		BCcExternalDealerPersonEO externalDealerPersonEO = null;
		Collection<BCcExternalDealerPersonEO> externalDealerPersonCollection = aDealerPersonEO.getExternalDealerPersonCollection();
		for (BCcExternalDealerPersonEO edpEO : externalDealerPersonCollection) {
			if (BCsObjectUtils.objectsEqual(aExternalSystemEO, edpEO.getExternalSystem())) {
				externalDealerPersonEO = edpEO;
				break;
			}
		}

		if (externalDealerPersonEO == null) {

			BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

			int ident = Integer.parseInt(String.valueOf(BCcEntityDependentDataId.resolveDataIdValue(aDealerPersonEO.getDealerPersonId())))
					+ IDENT_ADDITION_CONSTANT;

			BCcExternalDealerPersonEO edpEO = dealerDAO.findExternalDealerPerson(aExternalSystemEO.getExternalSystemId(), String.valueOf(ident));

			// if (edpEO != null) {
			// String lastExternalDealerPersonIdent =
			// dealerDAO.findLastExternalDealerPersonIdent(aExternalSystemEO.getExternalSystemId());
			// if (lastExternalDealerPersonIdent != null) {
			// ident = Integer.parseInt(lastExternalDealerPersonIdent);
			// }
			// }

			while (edpEO != null) {
				ident++;
				edpEO = dealerDAO.findExternalDealerPerson(aExternalSystemEO.getExternalSystemId(), String.valueOf(ident));
			}

			externalDealerPersonEO = new BCcExternalDealerPersonEO();
			externalDealerPersonEO.setDealerPerson(aDealerPersonEO);
			externalDealerPersonEO.setExternalSystem(aExternalSystemEO);
			externalDealerPersonEO.setExternalDealerPersonIdent(String.valueOf(ident));

			externalDealerPersonEO = dealerDAO.insertExternalDealerPerson(externalDealerPersonEO);
			externalDealerPersonCollection.add(externalDealerPersonEO);

			dealerDAO.flush();
		}

		return externalDealerPersonEO.getExternalDealerPersonIdent();
	}

	private void addKundeNumRow(Table aTbl, BCcCustomerEO aCustomerEO, BCcExternalSystemEO aExternalSystemEO) throws IOException {
		addKundeNumRow(
				aTbl,
				resolveExternalIdent(aCustomerEO, aExternalSystemEO),
				aCustomerEO.getBusinessCustomerNumber(),
				null,
				null,
				false,
				false);
	}

	private void addKundeNumRow(
			Table aTbl,
			String aKId,
			String aKNr,
			String aSysOwner,
			Date aSysDateTime,
			boolean aSysChange,
			boolean aSysDelete) throws IOException {
		aTbl.addRow(trunc(aKId, 10), trunc(aKNr, 10), trunc(aSysOwner, 20), aSysDateTime, aSysChange, aSysDelete);
	}

	private void addKundeHaendlerKontaktRow(Table aTbl, BCcCustomerEO aCustomerEO, BCcExternalSystemEO aExternalSystemEO) throws IOException {

		Long rdpId = aCustomerEO.getResponsibleDealerPerson() == null ? null : Long.parseLong(resolveExternalIdent(
				aCustomerEO.getResponsibleDealerPerson(),
				aExternalSystemEO));
		addKundeHaendlerKontaktRow(
				aTbl,
				resolveExternalIdent(aCustomerEO, aExternalSystemEO),
				aCustomerEO.getDealer().getDealerNumber(),
				1L,
				rdpId,
				null,
				false,
				false);
	}

	private void addKundeHaendlerKontaktRow(
			Table aTbl,
			String aKId,
			String aHdlNr,
			long aKontaktNr,
			Long aPersonId,
			Date aSysDateTime,
			boolean aSysChange,
			boolean aSysDelete) throws IOException {
		aTbl.addRow(trunc(aKId, 10), trunc(aHdlNr, 10), aKontaktNr, aPersonId, aSysDateTime, aSysChange, aSysDelete);
	}

	private void addKundeRow(Table aTbl, BCcCustomerEO aCustomerEO, BCcExternalSystemEO aExternalSystemEO) throws IOException {

		String branchName = aCustomerEO.getCustomerBranch() == null ? null : aCustomerEO.getCustomerBranch().getCustomerBranchName();
		Long empCount = aCustomerEO.getEmployeeCount() == null ? null : aCustomerEO.getEmployeeCount().longValue();

		String cctName = null;
		Date vtrDatum = null;
		Date kuendDatum = null;
		String geneh = null;
		boolean anlage = false;
		boolean lieferAbk = true;
		String comment = null;
		Date sysDate = null;
		boolean bst = false;
		boolean bsm = false;
		String vrbTyp = null;
		String vrbStat = null;
		String vvStatus = null;
		String vHdlNr = null;
		String wkz = null;
		String vkp = null;

		BCcCustomerContractEO lastCustomerContractEO = aCustomerEO.getLastCustomerContract();
		if (lastCustomerContractEO != null) {

			anlage = lastCustomerContractEO.isAppendixA();

			String internalComment = lastCustomerContractEO.getInternalComment();
			String externalComment = lastCustomerContractEO.getComment();
			if (StringUtils.isNotEmpty(internalComment)) {
				comment = "Intern: " + internalComment;
			}
			if (StringUtils.isNotEmpty(externalComment)) {
				externalComment = "Extern: " + externalComment;
				if (StringUtils.isEmpty(comment)) {
					comment = externalComment;
				}
				else {
					comment += externalComment;
				}
			}

			bst = lastCustomerContractEO.isCertificateSubsidiaries();
			bsm = lastCustomerContractEO.isCertificateEmployee();
			vHdlNr = lastCustomerContractEO.getDealerNumberForCustomer();

			BCnCustomerContractAdvertisingSubsidyType advertisingSubsidyType = lastCustomerContractEO.getAdvertisingSubsidyType();
			if (BCnCustomerContractAdvertisingSubsidyType.PERCENTAGE.equals(advertisingSubsidyType)) {
				BigDecimal gas = lastCustomerContractEO.getGlobalAdvertisingSubsidy();
				wkz = gas == null ? null : String.valueOf(gas);
			}
			else if (BCnCustomerContractAdvertisingSubsidyType.EURO.equals(advertisingSubsidyType)) {
				BigDecimal gas = lastCustomerContractEO.getGlobalAdvertisingSubsidy();
				vkp = gas == null ? null : String.valueOf(gas);
			}

			BCcCustomerContractHistoryEO lastCustomerContractHistoryEO = lastCustomerContractEO.getLastCustomerContractHistory();
			if (lastCustomerContractHistoryEO != null) {

				BCnCustomerContractState state = lastCustomerContractHistoryEO.getContractState();
				if (BCnCustomerContractState.ACTIVE.equals(state)) {
					vtrDatum = lastCustomerContractHistoryEO.getContractStateChangedAt();
					geneh = "Ja";
				}
				else if (BCnCustomerContractState.EXPIRED.equals(state)) {
					kuendDatum = lastCustomerContractHistoryEO.getContractStateChangedAt();
				}
				else if (BCnCustomerContractState.REFUSED.equals(state)) {
					geneh = "Nein";
				}

				vrbStat = BCsLocalizator.getText(state.getLocalizationKey());

				BCcCustomerContractTypeEO contractType = lastCustomerContractHistoryEO.getContractType();
				cctName = contractType.getCustomerContractTypeName();
				vrbTyp = contractType.getCustomerContractTypeName();

				String customerContractTypeCode = contractType.getCustomerContractTypeCode();
				if ("EN".equals(customerContractTypeCode) || "E".equals(customerContractTypeCode) || "1".equals(customerContractTypeCode)
						|| "2".equals(customerContractTypeCode) || "13".equals(customerContractTypeCode) || "J".equals(customerContractTypeCode)
						|| "5".equals(customerContractTypeCode) || "PROM".equals(customerContractTypeCode)) {
					lieferAbk = false;
				}

				sysDate = lastCustomerContractHistoryEO.getContractStateChangedAt();
			}

			boolean found = false;
			lastCustomerContractHistoryEO = null;
			Collection<BCcCustomerContractEO> customerContractCollection = aCustomerEO.getCustomerContractCollection();
			for (BCcCustomerContractEO customerContractEO : customerContractCollection) {
				if (found) {
					lastCustomerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();
					break;
				}
				if (customerContractEO.equals(lastCustomerContractEO)) {
					found = true;
				}
			}
			if (lastCustomerContractHistoryEO != null) {
				vvStatus = BCsLocalizator.getText(lastCustomerContractHistoryEO.getContractState().getLocalizationKey());
			}

		}

		BCcDealerEO dealerEO = aCustomerEO.getDealer();
		BCcSalesAreaEO salesAreaEO = dealerEO.getSalesArea();

		addKundeRow(
				aTbl,
				resolveExternalIdent(aCustomerEO, aExternalSystemEO),
				null,
				aCustomerEO.getCustomerName(),
				aCustomerEO.getZip(),
				aCustomerEO.getCity(),
				aCustomerEO.getStreet() + " " + aCustomerEO.getStreetNumber(),
				null,
				aCustomerEO.getPhone(),
				aCustomerEO.getFax(),
				null,
				null,
				null,
				null,
				branchName,
				empCount,
				salesAreaEO == null ? null : salesAreaEO.getRegion().getRegionName(),
				dealerEO.isMandantDealer() ? "Ü" : "R",
				dealerEO.getDealerNumber(),
				null,
				vtrDatum,
				kuendDatum,
				null,
				cctName,
				false,
				null,
				geneh,
				lieferAbk,
				anlage,
				false,
				null,
				null,
				comment,
				null,
				sysDate,
				false,
				false,
				bst,
				bsm,
				vrbTyp,
				vrbStat,
				"",
				vvStatus,
				"",
				vHdlNr,
				wkz,
				vkp);
	}

	private void addKundeRow(
			Table aTbl,
			String aKId,
			String aHiKId,
			String aKName,
			String aPlz,
			String aOrt,
			String aStrasse,
			String aPostfach,
			String aTel,
			String aFax,
			String aMobil,
			String aBezeichung,
			String aMail,
			String aWeb,
			String aBranche,
			Long aAnzahl,
			String aRD,
			String aRegional,
			String aHdlNr,
			Date aEVtrDatum,
			Date aVtrDatum,
			Date aKuendDatum,
			String aAbkommenGrup,
			String aInterneGruppe,
			boolean aAuskunft,
			String aBuergel,
			String aGeneh,
			boolean aLieferabk,
			boolean aAnlage,
			boolean aWKZ,
			String aHnrWKZ,
			String aExLA,
			String aKommentar,
			String aSysOwner,
			Date aSysDate,
			boolean aSysChange,
			boolean aSysDelete,
			boolean aBST,
			boolean aBSM,
			String aVTyp,
			String aVStatus,
			String aVJahr,
			String aVVStatus,
			String aVVJahr,
			String aVHdlNr,
			String aWKZ1,
			String aVKP) throws IOException {
		aTbl.addRow(
				trunc(aKId, 10),
				trunc(aHiKId, 10),
				trunc(aKName, 100),
				trunc(aPlz, 6),
				trunc(aOrt, 50),
				trunc(aStrasse, 50),
				trunc(aPostfach, 50),
				trunc(aTel, 20),
				trunc(aFax, 20),
				trunc(aMobil, 20),
				trunc(aBezeichung, 100),
				trunc(aMail, 50),
				trunc(aWeb, 50),
				trunc(aBranche, 100),
				aAnzahl,
				trunc(aRD, 20),
				trunc(aRegional, 1),
				trunc(aHdlNr, 10),
				aEVtrDatum,
				aVtrDatum,
				aKuendDatum,
				trunc(aAbkommenGrup, 10),
				trunc(aInterneGruppe, 20),
				aAuskunft,
				trunc(aBuergel, 10),
				trunc(aGeneh, 4),
				aLieferabk,
				aAnlage,
				aWKZ,
				trunc(aHnrWKZ, 6),
				trunc(aExLA, 10),
				aKommentar,
				trunc(aSysOwner, 20),
				aSysDate,
				aSysChange,
				aSysDelete,
				aBST,
				aBSM,
				trunc(aVTyp, 40),
				trunc(aVStatus, 20),
				trunc(aVJahr, 4),
				trunc(aVVStatus, 20),
				trunc(aVVJahr, 4),
				trunc(aVHdlNr, 50),
				trunc(aWKZ1, 50),
				trunc(aVKP, 50));
	}

	private void addPersonRow(Table aTbl, BCcCustomerPersonEO aCustomerPersonEO, BCcExternalSystemEO aExternalSystemEO) throws IOException {

		Long cpId = Long.parseLong(resolveExternalIdent(aCustomerPersonEO, aExternalSystemEO));
		String salName = aCustomerPersonEO.getSalutation() == null ? null : aCustomerPersonEO.getSalutation().getSalutationName();
		addPersonRow(
				aTbl,
				cpId,
				salName,
				null,
				aCustomerPersonEO.getFirstName(),
				null,
				aCustomerPersonEO.getLastName(),
				null,
				aCustomerPersonEO.getJobName(),
				null,
				aCustomerPersonEO.getBusinessPhone(),
				aCustomerPersonEO.getFax(),
				aCustomerPersonEO.getMobile(),
				aCustomerPersonEO.getEmail(),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aCustomerPersonEO.getComment(),
				null,
				false,
				false,
				false,
				null);
	}

	private void addPersonRow(Table aTbl, BCcDealerPersonEO aDealerPersonEO, BCcExternalSystemEO aExternalSystemEO) throws IOException {

		Long dpId = Long.parseLong(resolveExternalIdent(aDealerPersonEO, aExternalSystemEO));
		String salName = aDealerPersonEO.getSalutation() == null ? null : aDealerPersonEO.getSalutation().getSalutationName();
		String jobName = aDealerPersonEO.getJob() == null ? null : aDealerPersonEO.getJob().getJobName();
		addPersonRow(
				aTbl,
				dpId,
				salName,
				null,
				aDealerPersonEO.getFirstName(),
				null,
				aDealerPersonEO.getLastName(),
				null,
				jobName,
				null,
				aDealerPersonEO.getPhone(),
				null,
				aDealerPersonEO.getMobile(),
				aDealerPersonEO.getEmail(),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				false,
				false,
				false,
				null);
	}

	private void addPersonRow(
			Table aTbl,
			Long aPersonId,
			String aAnrede,
			String aTittel,
			String aVorname,
			String aVorname2,
			String aNachcname,
			String aNamZu,
			String aPos,
			String aAbt,
			String aTel,
			String aFax,
			String aMobil,
			String aMail,
			String aWeb,
			String aPPLZ,
			String aPOrt,
			String aPStrasse,
			String aPTel,
			String aPFax,
			String aPMobil,
			String aPMail,
			String aKomment,
			Date aSysDate,
			boolean aSysChange,
			boolean aSysDelete,
			boolean aNewsletter,
			String aFM) throws IOException {
		aTbl.addRow(
				aPersonId,
				trunc(aAnrede, 10),
				trunc(aTittel, 20),
				trunc(aVorname, 30),
				trunc(aVorname2, 30),
				trunc(aNachcname, 30),
				trunc(aNamZu, 10),
				trunc(aPos, 50),
				trunc(aAbt, 50),
				trunc(aTel, 20),
				trunc(aFax, 20),
				trunc(aMobil, 20),
				trunc(aMail, 50),
				trunc(aWeb, 50),
				trunc(aPPLZ, 6),
				trunc(aPOrt, 50),
				trunc(aPStrasse, 50),
				trunc(aPTel, 20),
				trunc(aPFax, 20),
				trunc(aPMobil, 20),
				trunc(aPMail, 50),
				aKomment,
				aSysDate,
				aSysChange,
				aSysDelete,
				aNewsletter,
				aFM);
	}

	private void addKundeKontaktRow(
			Table aTbl,
			int aOrd,
			BCcCustomerEO aCustomerEO,
			BCcCustomerPersonEO aCustomerPersonEO,
			BCcExternalSystemEO aExternalSystemEO) throws IOException {

		long cpId = Long.parseLong(resolveExternalIdent(aCustomerPersonEO, aExternalSystemEO));
		addKundeKontaktRow(aTbl, resolveExternalIdent(aCustomerEO, aExternalSystemEO), aOrd, cpId, null, false, false);
	}

	private void addKundeKontaktRow(
			Table aTbl,
			String aKId,
			long aKontNr,
			long aPersonId,
			Date aSysDate,
			boolean aSysChange,
			boolean aSysDelete) throws IOException {
		aTbl.addRow(trunc(aKId, 10), aKontNr, aPersonId, aSysDate, aSysChange, aSysDelete);
	}

	private void addHaendlerKontaktRow(
			Table aTbl,
			int aOrd,
			BCcDealerEO aDealerEO,
			BCcDealerPersonEO aDealerPersonEO,
			BCcExternalSystemEO aExternalSystemEO) throws IOException {

		long dpId = Long.parseLong(resolveExternalIdent(aDealerPersonEO, aExternalSystemEO));
		addHaendlerKontaktRow(aTbl, aDealerEO.getDealerNumber(), aOrd, dpId, null, false, false);
	}

	private void addHaendlerKontaktRow(
			Table aTbl,
			String aHdlNr,
			long aKontNr,
			long aPersonId,
			Date aSysDate,
			boolean aSysChange,
			boolean aSysDelete) throws IOException {
		aTbl.addRow(trunc(aHdlNr, 10), aKontNr, aPersonId, aSysDate, aSysChange, aSysDelete);
	}

	private void addFuhrpatkProfilRow(Table aTbl, BCcCustomerEO aCustomerEO, BCcExternalSystemEO aExternalSystemEO) throws IOException {

		Long anzahl = 0L;
		Long estimatedTotal = null;

		Collection<BCcCustomerVehicleSegmentEO> customerVehicleSegmentCollection = aCustomerEO.getCustomerVehicleSegmentCollection();
		for (BCcCustomerVehicleSegmentEO customerVehicleSegmentEO : customerVehicleSegmentCollection) {
			Integer tvc = customerVehicleSegmentEO.getTotalVehicleCount();
			if (customerVehicleSegmentEO.getVehicleSegment().isEstimatedTotal()) {
				estimatedTotal = toLong(tvc);
			}
			else {
				anzahl += tvc == null ? 0 : tvc.longValue();
			}
		}

		anzahl = anzahl == 0L ? estimatedTotal : anzahl;

		BCcFinancingTypeEO financingTypeEO = aCustomerEO.getFinancingType();
		String financingType = financingTypeEO == null ? null : financingTypeEO.getFinancingTypeName();

		BCcFinancingProviderEO financingProviderEO = aCustomerEO.getFinancingProvider();
		String financingProvider = financingProviderEO == null ? null : financingProviderEO.getFinancingProviderName();

		addFuhrparkProfilRow(
				aTbl,
				resolveExternalIdent(aCustomerEO, aExternalSystemEO),
				anzahl,
				toLong(aCustomerEO.getAnnualPrivateVehicleMileage()),
				toLong(aCustomerEO.getPrivateVehicleLifetime()),
				toLong(aCustomerEO.getVehicleAnnualDemand()),
				toLong(aCustomerEO.getVehicleAnnualDemandForMandant()),
				financingType,
				financingProvider,
				false,
				false,
				false,
				null,
				false,
				false);
	}

	private void addFuhrparkProfilRow(
			Table aTbl,
			String aKId,
			Long aAnzahlFzg,
			Long aLaufleistung,
			Long aNuz,
			Long aJahres,
			Long aPotPeu,
			String aFinArt,
			String aFinLeist,
			boolean aGrantie,
			boolean aService,
			boolean aLease,
			Date aSysDate,
			boolean aSysChange,
			boolean aSysDelete) throws IOException {
		aTbl.addRow(
				trunc(aKId, 10),
				aAnzahlFzg,
				aLaufleistung,
				aNuz,
				aJahres,
				aPotPeu,
				trunc(aFinArt, 50),
				trunc(aFinLeist, 50),
				aGrantie,
				aService,
				aLease,
				aSysDate,
				aSysChange,
				aSysDelete);
	}

	private void addKonditionsRow(
			Table aTbl,
			BCcCustomerEO aCustomerEO,
			BCcCustomerContractEO aCustomerContractEO,
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO,
			BCcExternalSystemEO aExternalSystemEO) throws IOException {

		Long anzahl = toLong(aCustomerContractCarModelBonusEO.getCarCount());
		Double nachlass = toDouble(aCustomerContractCarModelBonusEO.getDiscount());
		Double praemie = toDouble(aCustomerContractCarModelBonusEO.getBonus());

		if (anzahl == null && nachlass == null && praemie == null) {
			return;
		}

		String modelName = null;
		BCcCustomerContractConditionCarModelEO customerContractConditionCarModelEO = aCustomerContractCarModelBonusEO.getCustomerContractConditionCarModel();
		if (customerContractConditionCarModelEO != null) {
			BCcCarModelEO carModelEO = customerContractConditionCarModelEO.getCarModel();
			if (carModelEO != null) {
				modelName = carModelEO.getCarModelName();
			}
		}

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(aCustomerContractEO.getValidSince());
		Long year = toLong(calendar.get(Calendar.YEAR));

		addKonditionsRow(
				aTbl,
				resolveExternalIdent(aCustomerEO, aExternalSystemEO),
				modelName,
				anzahl,
				nachlass,
				praemie,
				year,
				null,
				false,
				false);
	}

	private void addKonditionsRow(
			Table aTbl,
			String aKId,
			String aModell,
			Long aAnzahl,
			Double aNachlass,
			Double aBKPraemie,
			Long aJahr,
			Date aSysDate,
			boolean aSysChange,
			boolean aSysDelete) throws IOException {
		aTbl.addRow(trunc(aKId, 10), trunc(aModell, 40), aAnzahl, aNachlass, aBKPraemie, aJahr, aSysDate, aSysChange, aSysDelete);
	}

	private String trunc(String aStr, int aSize) {
		if (aStr == null) {
			return null;
		}
		if (aStr.length() <= aSize) {
			return aStr;
		}

		String truncStr = aStr.substring(0, aSize);

		this.getLogger().warn("The value [" + aStr + "] has been truncated [" + truncStr + "]");

		return truncStr;
	}

	private Double toDouble(BigDecimal aBD) {
		return aBD == null ? null : aBD.doubleValue();
	}

	private Long toLong(Integer aInt) {
		return aInt == null ? null : aInt.longValue();
	}
}
