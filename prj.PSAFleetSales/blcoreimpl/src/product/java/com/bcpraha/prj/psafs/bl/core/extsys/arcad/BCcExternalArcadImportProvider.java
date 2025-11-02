package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import java.util.Collections;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.dealer.BCiArcadDealer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerStatusEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcUsedCarDealerTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;

/**
 * <p>
 * Title: {@link BCcExternalArcadImportProvider}
 * </p>
 * <p>
 * Description: Arcad dealer import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 3. 12. 2013 15:33:21
 */
@Service
public class BCcExternalArcadImportProvider extends BCcExternalCommonImportProvider implements BCiExternalArcadImportProvider {

	@Override
	public boolean importData(BCnMandant aMandant, BCiArcadDealer aDealer, StringBuilder aViolationCollector) {

		BCnArcadDealerStatus dealerStatus = resolveDealerStatus(aDealer);
		if (dealerStatus == null) {
			getLogger().info("A token has been skipped - invalid dealer status [" + aDealer.getStatus() + "]! HDL_NR: " + aDealer.getHdlNr());
			return false;
		}
		else if (BCnArcadDealerStatus.ACTIVE.equals(dealerStatus) && (StringUtils.isEmpty(aDealer.getRdNr())
				|| StringUtils.isEmpty(aDealer.getDistNr()))) {
			getLogger().info("A token has been skipped - empty region / sales area code for active dealer! HDL_NR: " + aDealer.getHdlNr());
			return false;
		}
		else if ((BCnMandant.CITROEN.equals(aMandant) || BCnMandant.DS.equals(aMandant)) && !aDealer.getHdlNr().startsWith("00")
				&& aDealer.getHdlNr().length() == 6) {
			getLogger().info(
					"A token has been skipped - this dealer is a subsidiary dealer and hence is not to be imported! HDL_NR: " + aDealer.getHdlNr());
			return false;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		// Find/update/insert dealer
		String dealerNumber = aDealer.getHdlNr();
		BCcDealerEO dealerEO = dealerDAO.findDealer(mandantEO.getMandantId(), dealerNumber);
		List<String> dealerIds = Collections.singletonList(dealerNumber);

		boolean isDealerValid = false;

		if (dealerEO == null) {

			/* Insert new dealer only if it's not an agency ... */
			boolean importNewDealer = resolveImportNewDealer(aMandant, aDealer);
			if (BCnArcadDealerStatus.ACTIVE.equals(dealerStatus) && importNewDealer) {

				dealerNumber = normalizeDealerNumber(aMandant, dealerNumber);

				dealerEO = new BCcDealerEO();
				dealerEO.setMandant(mandantEO);
				dealerEO.setDealerNumber(dealerNumber);

				fillDealerEO(dealerEO, aDealer, dealerIds, dealerStatus, aViolationCollector);

				isDealerValid = validateInsert(dealerEO, dealerIds, aViolationCollector) && dealerEO.isActive();
				if (isDealerValid) {
					dealerDAO.insertDealer(dealerEO);
				}
			}
		}
		else {
			fillDealerEO(dealerEO, aDealer, dealerIds, dealerStatus, aViolationCollector);
			isDealerValid = validateUpdate(dealerEO, dealerDAO, dealerIds, aViolationCollector);
		}

		return isDealerValid;
	}

	/**
	 * Fills dealer data
	 *
	 * @param aDealerEO Dealer data to fill
	 * @param aDealer arcad dealer data
	 * @param aDealerIdentification dealer identification
	 * @param aDealerStatus dealer status
	 * @param aViolationCollector violation collector
	 */
	private void fillDealerEO(
			BCcDealerEO aDealerEO,
			BCiArcadDealer aDealer,
			final List<String> aDealerIdentification,
			BCnArcadDealerStatus aDealerStatus,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDealerStatusEO dealerStatusEO = findDealerStatus(aDealerStatus);
		BCcSalesAreaEO salesAreaEO = resolveSalesArea(
				aDealer.getDistNr(),
				aDealer.getRdNr(),
				aDealerEO.getMandant(),
				aDealerIdentification,
				aViolationCollector);
		BCcSalesAreaEO kamSalesAreaEO = systemDAO.findKamSalesArea(aDealerEO.getMandantId(), aDealer.getPlz());

		BCcUsedCarDealerTypeEO usedCarDealerTypeEO = findUsedCarDealerType(aDealer.getProf());
		BCcDealerEO mainDealerEO = dealerDAO.findDealer(aDealerEO.getMandantId(), aDealer.getIdHaupthaendler());
		boolean ownedByMandant = resolveOwnedByMandant(aDealerEO.getMandant().getMandant(), aDealer);
		boolean mandantDealer = resolveMandantDealer(aDealerEO.getMandant().getMandant(), aDealer);

		String brokerForDealerNr = aDealer.getIdVermittlungsgeber();
		BCcDealerEO brokerForDealerEO = null;
		if (StringUtils.isNotEmpty(brokerForDealerNr)) {
			brokerForDealerEO = dealerDAO.findDealer(aDealerEO.getMandantId(), brokerForDealerNr);
		}

		aDealerEO.setDealerName(aDealer.getName());
		aDealerEO.setRrdiNumber(aDealer.getHldrNrRrdi());
		aDealerEO.setStreet(aDealer.getStrasse().getStreetName());
		aDealerEO.setStreetNumber(aDealer.getStrasse().getStreetNumber());
		aDealerEO.setCity(aDealer.getOrt());
		aDealerEO.setZip(aDealer.getPlz());
		aDealerEO.setPhone(aDealer.getTel1());
		aDealerEO.setFax(aDealer.getFax());
		aDealerEO.setEmail(aDealer.getEmail());
		aDealerEO.setWww(aDealer.getWww());
		aDealerEO.setSalesContract(Boolean.TRUE.equals(aDealer.getNwStandort()));
		aDealerEO.setServiceContract(Boolean.TRUE.equals(aDealer.getsStandort()));
		aDealerEO.setSparePartsSalesContract(Boolean.TRUE.equals(aDealer.getEtStandort()));
		aDealerEO.setDealerStatus(dealerStatusEO);
		aDealerEO.setSalesArea(salesAreaEO);
		aDealerEO.setKamSalesArea(kamSalesAreaEO);
		aDealerEO.setUsedCarDealerType(usedCarDealerTypeEO);
		aDealerEO.setMainDealer(mainDealerEO);
		aDealerEO.setOwnedByMandant(ownedByMandant);
		aDealerEO.setMandantDealer(mandantDealer);
		aDealerEO.setBrokerForDealer(brokerForDealerEO);
	}

	private boolean resolveOwnedByMandant(BCnMandant aMandant, BCiArcadDealer aDealer) {

		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			String name = aDealer.getName();
			return name != null && name.toLowerCase().contains("commerce gmbh");
		}
		else {
			Boolean eigeneFiliale = aDealer.getEigeneFiliale();
			return Boolean.TRUE.equals(eigeneFiliale);
		}
	}

	private boolean resolveMandantDealer(BCnMandant aMandant, BCiArcadDealer aDealer) {

		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return "199800".equals(aDealer.getHdlNr());
		}
		else if (BCnMandant.CITROEN.equals(aMandant)) {
			return "9998".equals(aDealer.getHdlNr());
		}
		else if (BCnMandant.DS.equals(aMandant)) {
			return "6668".equals(aDealer.getHdlNr());
		}
		else {
			throw new IllegalArgumentException("Unknown mandant [" + aMandant + "]");
		}
	}

	private String normalizeDealerNumber(BCnMandant aMandant, String aDealerNumber) {

		final int minLenght;

		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			minLenght = 6;
		}
		else if (BCnMandant.CITROEN.equals(aMandant)) {
			minLenght = 4;
		}
		else if (BCnMandant.DS.equals(aMandant)) {
			minLenght = 4;
		}
		else {
			throw new IllegalArgumentException("Unknown mandant [" + aMandant + "]");
		}

		String dealerNumber = aDealerNumber;

		/* The leading zeros have to be removed */
		while ((dealerNumber != null) && (dealerNumber.startsWith("0") && (dealerNumber.length() > minLenght))) {
			dealerNumber = dealerNumber.substring(1);
		}

		return dealerNumber;
	}

	private BCcDealerStatusEO findDealerStatus(BCnArcadDealerStatus aDealerStatus) {

		if (aDealerStatus == null) {
			return null;
		}

		return getDaoManager().getDealerDAO().findDealerStatus(aDealerStatus.getStatusCode());
	}

	private BCcSalesAreaEO resolveSalesArea(
			String aSalesAreaCode,
			String aRegionCode,
			BCcMandantEO aMandantEO,
			List<String> aDealerIdentification,
			StringBuilder aViolationCollector) {

		if (StringUtils.isEmpty(aSalesAreaCode) || StringUtils.isEmpty(aRegionCode)) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcSalesAreaEO salesAreaEO = systemDAO.findSalesArea(aMandantEO.getMandantId(), aSalesAreaCode);
		if (salesAreaEO != null) {
			return salesAreaEO;
		}

		BCcRegionEO regionEO = systemDAO.findRegion(aMandantEO.getMandantId(), aRegionCode);
		if (regionEO == null) {

			regionEO = new BCcRegionEO();
			regionEO.setMandant(aMandantEO);
			regionEO.setRegionCode(aRegionCode);
			regionEO.setRegionName(aRegionCode);
			regionEO.setDealerRegion(true);

			if (validateInsert(regionEO, aDealerIdentification, aViolationCollector)) {
				regionEO = systemDAO.insertRegion(regionEO);
			}
		}

		salesAreaEO = new BCcSalesAreaEO();
		salesAreaEO.setMandant(aMandantEO);
		salesAreaEO.setSalesAreaCode(aSalesAreaCode);
		salesAreaEO.setSalesAreaName(aSalesAreaCode);
		salesAreaEO.setRegion(regionEO);
		salesAreaEO.setKamSalesArea(false);

		if (validateInsert(salesAreaEO, aDealerIdentification, aViolationCollector)) {
			salesAreaEO = systemDAO.insertSalesArea(salesAreaEO);
		}

		return salesAreaEO;
	}

	private BCcUsedCarDealerTypeEO findUsedCarDealerType(String aType) {

		if (aType == null) {
			return null;
		}
		String type = "professional".equals(aType.toLowerCase()) ? "P" : "professional center".equals(aType.toLowerCase()) ? "C" : aType;

		return getDaoManager().getDealerDAO().findUsedCarDealerType(type);
	}

	/**
	 * Resolves whether the new dealer can be imported or not. The conditions depends on mandant
	 *
	 * @param aMandant Mandant
	 * @param aDealer Arcad dealer data
	 * @return <code>true</code> if the dealer can be imported; <code>false</code> otherwise
	 */
	private boolean resolveImportNewDealer(BCnMandant aMandant, BCiArcadDealer aDealer) {
		if (BCnMandant.CITROEN.equals(aMandant) || BCnMandant.DS.equals(aMandant)) {
			if (!Boolean.TRUE.equals(aDealer.getNwStandort())) {
				return false;
			}
			if (!StringUtils.isEmpty(aDealer.getIdVermittlungsgeber())) {
				return false;
			}
		}

		return true;
	}

	private BCnArcadDealerStatus resolveDealerStatus(BCiArcadDealer aDealer) {

		String status = aDealer.getStatus();
		Boolean nwStandort = aDealer.getNwStandort();

		if ("aktiv".equalsIgnoreCase(status)) {
			return Boolean.TRUE.equals(nwStandort) ? BCnArcadDealerStatus.ACTIVE : BCnArcadDealerStatus.INACTIVE;
		}
		else if ("inaktiv".equalsIgnoreCase(status)) {
			return BCnArcadDealerStatus.INACTIVE;
		}
		else {
			return null;
		}
	}

	private enum BCnArcadDealerStatus {
		ACTIVE("1"), INACTIVE("0");

		private final String statusCode;

		BCnArcadDealerStatus(String aCode) {
			statusCode = aCode;
		}

		/**
		 * Getter for property 'statusCode'.
		 *
		 * @return Value for property 'statusCode'.
		 */
		public String getStatusCode() {
			return statusCode;
		}
	}

}
