package com.bcpraha.prj.sdsc.bl.core.extsys.dwh;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxFatalException;
import com.bcpraha.prj.sdsc.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDealerPartnershipEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalGsDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalGsDealerGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcRegionEO;

/**
 * <p>
 * Title: {@link BCcExternalDwhDealerImportProvider}
 * </p>
 * <p>
 * Description: External dwh import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.12.2018 14:39
 */
@Service
public class BCcExternalDwhDealerImportProvider extends BCcExternalCommonImportProvider implements BCiExternalDwhDealerImportProvider {

	@Override
	public boolean importDealerData(
			BCcDataId aDealerId,
			String aDealerNumber,
			boolean aSynchronizeDealerPartnership) {

		if ((aDealerId == null && aDealerNumber == null) || (aDealerId != null && aDealerNumber != null)) {
			throw new IllegalArgumentException("Exactly one identifier have to be used!");
		}

		/* Initialize supportive services */

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		boolean updated = false;

		/* Resolve data */
		BCcDealerEO dealerEO;
		if (aDealerId != null) {
			dealerEO = dealerDAO.getDealer(aDealerId, LockMode.PESSIMISTIC_WRITE);
		}
		else {
			dealerEO = dealerDAO.findDealer(aDealerNumber);
			if (dealerEO == null) {
				dealerEO = new BCcDealerEO();
				dealerEO.setDealerNumber(aDealerNumber);

				dealerEO = dealerDAO.insertDealer(dealerEO);
			}
		}

		BCcExternalGsDealerEO externalDealerEO = dealerEO.getExternalDealer();

		/* Check if the dealer number has been changed ... */
		if (externalDealerEO != null) {
			if (!BCsObjectUtils.objectsEqual(dealerEO.getDealerNumber(), externalDealerEO.getDealerNumber())) {
				/* If the dealer number has been changed, disconnect the dealer */
				dealerEO.setExternalDealer(null);
				dealerEO.setParentDealer(null);
				externalDealerEO = null;
				updated = true;
			}
		}

		if (externalDealerEO == null) {
			/* The external dealer relation does not exist */
			externalDealerEO = dealerDAO.findExternalGsDealer(dealerEO.getDealerNumber());
			if (externalDealerEO == null) {
				dealerEO.setExternalDealer(null);
				dealerEO.setParentDealer(null);

				boolean dealerPartnershipRelationsDeleted = deleteDealerPartnershipRelations(dealerEO, null, null);
				if (dealerPartnershipRelationsDeleted) {
					updated = true;
				}
			}
			else {
				updated = true;

				BCcDealerEO previousDealerEO = dealerDAO.findDealer(externalDealerEO.getDealerIdent());
				if (previousDealerEO != null) {
					previousDealerEO.setExternalDealer(null);
					previousDealerEO.setParentDealer(null);

					dealerDAO.flush();
				}

				BCcDistrictEO districtEO = synchronizeDistrictAndRegion(externalDealerEO);

				dealerEO.setDealerName(externalDealerEO.getDealerName());
				dealerEO.setDealerShortName(externalDealerEO.getDealerShortName());
				dealerEO.setExternalDealer(externalDealerEO);
				dealerEO.setStreet(externalDealerEO.getStreet());
				dealerEO.setCity(externalDealerEO.getCity());
				dealerEO.setZip(externalDealerEO.getZip());
				dealerEO.setDistrict(districtEO);
				dealerEO.setIsADealer(externalDealerEO.getIsADealer());
				dealerEO.setIsServiceDealer(externalDealerEO.getIsServiceDealer());
				dealerEO.setIsMajorCustomerDealer(externalDealerEO.getIsMajorCustomerDealer());

				Long externalParentDealerIdent = externalDealerEO.getParentDealerIdent();
				updateParentDealer(dealerEO, externalParentDealerIdent);

				Collection<BCcExternalGsDealerGroupEO> externalDealerGroupCollection = externalDealerEO.getDealerGroupCollection();
				for (BCcExternalGsDealerGroupEO externalDealerGroupEO : externalDealerGroupCollection) {
					Integer year = externalDealerGroupEO.getYear();
					Long externalDealerGroupIdent = externalDealerGroupEO.getDealerGroupIdent();

					deleteDealerPartnershipRelations(dealerEO, year, externalDealerGroupIdent);
					insertDealerPartnershipRelation(dealerEO, year, externalDealerGroupIdent);
				}
			}
		}
		else {
			BCcDistrictEO districtEO = synchronizeDistrictAndRegion(externalDealerEO);

			if (!BCsObjectUtils.objectsEqual(dealerEO.getDealerName(), externalDealerEO.getDealerName())) {
				dealerEO.setDealerName(externalDealerEO.getDealerName());
				updated = true;
			}
			if (!BCsObjectUtils.objectsEqual(dealerEO.getDealerShortName(), externalDealerEO.getDealerShortName())) {
				dealerEO.setDealerShortName(externalDealerEO.getDealerShortName());
				updated = true;
			}
			if (!BCsObjectUtils.objectsEqual(dealerEO.getStreet(), externalDealerEO.getStreet())) {
				dealerEO.setStreet(externalDealerEO.getStreet());
				updated = true;
			}
			if (!BCsObjectUtils.objectsEqual(dealerEO.getCity(), externalDealerEO.getCity())) {
				dealerEO.setCity(externalDealerEO.getCity());
				updated = true;
			}
			if (!BCsObjectUtils.objectsEqual(dealerEO.getZip(), externalDealerEO.getZip())) {
				dealerEO.setZip(externalDealerEO.getZip());
				updated = true;
			}
			if (!BCsObjectUtils.objectsEqual(dealerEO.getDistrict(), districtEO)) {
				dealerEO.setDistrict(districtEO);
				updated = true;
			}
			if (!BCsObjectUtils.objectsEqual(dealerEO.getIsADealer(), externalDealerEO.getIsADealer())) {
				dealerEO.setIsADealer(externalDealerEO.getIsADealer());
				updated = true;
			}
			if (!BCsObjectUtils.objectsEqual(dealerEO.getIsServiceDealer(), externalDealerEO.getIsServiceDealer())) {
				dealerEO.setIsServiceDealer(externalDealerEO.getIsServiceDealer());
				updated = true;
			}
			if (!BCsObjectUtils.objectsEqual(dealerEO.getIsMajorCustomerDealer(), externalDealerEO.getIsMajorCustomerDealer())) {
				dealerEO.setIsMajorCustomerDealer(externalDealerEO.getIsMajorCustomerDealer());
				updated = true;
			}

			boolean parentDealerUpdated = updateParentDealer(dealerEO, externalDealerEO.getParentDealerIdent());
			if (parentDealerUpdated) {
				updated = true;
			}

			Collection<BCcExternalGsDealerGroupEO> externalDealerGroupCollection = externalDealerEO.getDealerGroupCollection();
			for (BCcExternalGsDealerGroupEO externalDealerGroupEO : externalDealerGroupCollection) {
				Integer year = externalDealerGroupEO.getYear();
				Long externalDealerGroupId = externalDealerGroupEO.getDealerGroupIdent();

				boolean dealerParnershipRelationsDeleted = deleteDealerPartnershipRelations(dealerEO, year, externalDealerGroupId);
				if (dealerParnershipRelationsDeleted) {
					updated = true;
				}

				boolean dealerParnershipRelationInserted = insertDealerPartnershipRelation(dealerEO, year, externalDealerGroupId);
				if (dealerParnershipRelationInserted) {
					updated = true;
				}
			}
		}

		if (aSynchronizeDealerPartnership) {
			List<BCcDealerPartnershipEO> dealerPartnershipList = new ArrayList<>(dealerEO.getDealerPartnershipCollection());
			for (BCcDealerPartnershipEO dealerPartnershipEO : dealerPartnershipList) {
				importDealerPartnershipData(dealerPartnershipEO.getDealerPartnershipId());
			}
		}

		return updated;

	}

	/**
	 * Deletes the dealer partnership relations
	 *
	 * @param aDealerEO Dealer EO
	 * @param aYear the year
	 * @param aExcludeExternalDealerGroupIdent Identifier of excluded external dealer group
	 * @return <code>true</code> if any relation has been changed; <code>false</code> otherwise
	 */
	private boolean deleteDealerPartnershipRelations(BCcDealerEO aDealerEO, Integer aYear, Long aExcludeExternalDealerGroupIdent) {
		boolean deleted = false;

		Collection<BCcDealerPartnershipEO> dealerPartnershipCollection = aDealerEO.getDealerPartnershipCollection();
		List<BCcDealerPartnershipEO> dealerPartnershipList = dealerPartnershipCollection.stream()
				.filter(e -> {
					if (aYear != null) {
						if (!BCsObjectUtils.objectsEqual(e.getYear(), aYear)) {
							return false;
						}
					}
					if (aExcludeExternalDealerGroupIdent != null) {
						if (BCsObjectUtils.objectsEqual(e.getExternalDealerPartnershipIdent(), aExcludeExternalDealerGroupIdent)) {
							return false;
						}
					}

					return true;
				})
				.collect(Collectors.toList());

		for (BCcDealerPartnershipEO dealerPartnershipEO : dealerPartnershipList) {

			Collection<BCcDealerEO> dealerCollection = dealerPartnershipEO.getDealerCollection();
			dealerCollection.remove(aDealerEO);
			dealerPartnershipCollection.remove(dealerPartnershipEO);

			deleted = true;
		}

		return deleted;
	}

	/**
	 * Inserts the dealer partnership relation
	 *
	 * @param aDealerEO Dealer EO
	 * @param aYear the year
	 * @param aExternalDealerGroupIdent Identifier of external dealer group
	 * @return <code>true</code> if any relation has been changed; <code>false</code> otherwise
	 */
	private boolean insertDealerPartnershipRelation(BCcDealerEO aDealerEO, Integer aYear, Long aExternalDealerGroupIdent) {
		if (aExternalDealerGroupIdent == null) {
			return false;
		}

		Collection<BCcDealerPartnershipEO> dealerPartnershipCollection = aDealerEO.getDealerPartnershipCollection();
		boolean found = dealerPartnershipCollection.stream().anyMatch(e -> BCsObjectUtils.objectsEqual(e.getYear(), aYear)
				&& BCsObjectUtils.objectsEqual(e.getExternalDealerPartnershipIdent(), aExternalDealerGroupIdent));

		if (found) {
			return false;
		}
		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerPartnershipEO dealerPartnershipEO = dealerDAO.findDealerPartnership(aYear, aExternalDealerGroupIdent);
		if (dealerPartnershipEO == null) {
			dealerPartnershipEO = new BCcDealerPartnershipEO();
			dealerPartnershipEO.setYear(aYear);
			dealerPartnershipEO.setExternalDealerPartnershipIdent(aExternalDealerGroupIdent);

			dealerPartnershipEO = dealerDAO.insertDealerPartnership(dealerPartnershipEO);
		}

		dealerPartnershipEO.getDealerCollection().add(aDealerEO);
		aDealerEO.getDealerPartnershipCollection().add(dealerPartnershipEO);

		return true;
	}

	/**
	 * Updates parent dealer
	 *
	 * @param aDealerEO Dealer EO
	 * @param aExternalParentDealerIdent external parent dealer ident
	 * @return <code>true</code> if parent dealer has been changed; <code>false</code> otherwise
	 */
	private boolean updateParentDealer(BCcDealerEO aDealerEO, Long aExternalParentDealerIdent) {
		/* Initialize supportive services */
		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		/* Resolve external parent dealer */
		BCcExternalGsDealerEO externalGsParentDealerEO;
		if (aExternalParentDealerIdent == null) {
			externalGsParentDealerEO = null;
		}
		else {
			externalGsParentDealerEO = dealerDAO.findExternalGsDealer(aExternalParentDealerIdent);
		}

		BCcDealerEO parentDealerEO = aDealerEO.getParentDealer();

		if (externalGsParentDealerEO == null) {
			aDealerEO.setParentDealer(null);
			return parentDealerEO != null;
		}
		else {
			if (parentDealerEO != null) {
				if (BCsObjectUtils.objectsEqual(parentDealerEO.getDealerNumber(), externalGsParentDealerEO.getDealerNumber())) {
					return false;
				}
			}

			parentDealerEO = dealerDAO.findDealer(externalGsParentDealerEO.getDealerNumber());
			if (parentDealerEO == null) {

				parentDealerEO = new BCcDealerEO();
				parentDealerEO.setDealerNumber(externalGsParentDealerEO.getDealerNumber());

				dealerDAO.insertDealer(parentDealerEO);
			}

			aDealerEO.setParentDealer(parentDealerEO);

			return true;
		}
	}

	/**
	 * Synchronizes district and region
	 *
	 * @param aExternalDealerEO External dealer EO
	 * @return District EO
	 */
	private BCcDistrictEO synchronizeDistrictAndRegion(BCcExternalGsDealerEO aExternalDealerEO) {

		/* Initialize supportive services */
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Long externalRegionIdent = aExternalDealerEO.getRegionIdent();
		if (externalRegionIdent == null) {
			return null;
		}

		Long externalDistrictIdent = aExternalDealerEO.getDistrictIdent();
		if (externalDistrictIdent == null) {
			return null;
		}

		BCcRegionEO regionEO = systemDAO.findRegion(externalRegionIdent);
		if (regionEO == null) {
			regionEO = new BCcRegionEO();
			regionEO.setExternalRegionIdent(externalRegionIdent);
			regionEO.setRegionCode(aExternalDealerEO.getRegionCode());
			regionEO.setRegionName(aExternalDealerEO.getRegionName());

			systemDAO.insertRegion(regionEO);
		}
		else {
			regionEO.setRegionCode(aExternalDealerEO.getRegionCode());
			regionEO.setRegionName(aExternalDealerEO.getRegionName());
		}

		BCcDistrictEO districtEO = systemDAO.findDistrict(externalDistrictIdent);
		if (districtEO == null) {
			districtEO = new BCcDistrictEO();
			districtEO.setExternalDistrictIdent(externalDistrictIdent);
			districtEO.setDistrictCode(aExternalDealerEO.getDistrictCode());
			districtEO.setDistrictName(aExternalDealerEO.getDistrictName());
			districtEO.setRegion(regionEO);

			systemDAO.insertDistrict(districtEO);
		}
		else {
			districtEO.setDistrictCode(aExternalDealerEO.getDistrictCode());
			districtEO.setDistrictName(aExternalDealerEO.getDistrictName());
			districtEO.setRegion(regionEO);
		}

		return districtEO;
	}

	@Override
	public boolean importDealerPartnershipData(BCcDataId aDealerPartnershipId) {
		/* Initialize supportive services */

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		/* Resolve data */
		BCcDealerPartnershipEO dealerPartnershipEO = dealerDAO.getDealerPartnership(
				aDealerPartnershipId,
				LockMode.NONE);

		Integer year = dealerPartnershipEO.getYear();
		Long externalDealerPartnershipIdent = dealerPartnershipEO.getExternalDealerPartnershipIdent();

		Set<String> existingPartnerDealerNumberSet = dealerPartnershipEO.getDealerCollection().stream().map(BCcDealerEO::getDealerNumber).collect(
				Collectors.toSet());
		Set<String> newPartnerDealerNumberSet = new HashSet<>();

		List<BCcExternalGsDealerEO> externalGsDealerList = dealerDAO.getExternalGsDealerList(
				externalDealerPartnershipIdent,
				year);
		if (externalGsDealerList.isEmpty()) {
			/* The dealer group no longer exists -> it has to be deleted */
			dealerDAO.deleteDealerPartnership(dealerPartnershipEO);
			return true;
		}

		for (BCcExternalGsDealerEO externalGsDealerEO : externalGsDealerList) {
			if (!existingPartnerDealerNumberSet.remove(externalGsDealerEO.getDealerNumber())) {
				newPartnerDealerNumberSet.add(externalGsDealerEO.getDealerNumber());
			}
		}

		boolean updated = false;

		/* Remove old partners */
		if (!existingPartnerDealerNumberSet.isEmpty()) {
			updated = true;

			for (String dealerNumber : existingPartnerDealerNumberSet) {
				BCcDealerEO dealerEO = dealerDAO.findDealer(dealerNumber);
				if (dealerEO == null) {
					throw new BCxFatalException("Dealer [" + dealerNumber + "] was not found");
				}

				dealerEO.getDealerPartnershipCollection().remove(dealerPartnershipEO);
				dealerPartnershipEO.getDealerCollection().remove(dealerEO);
			}
		}

		/* Insert new partners */
		if (!newPartnerDealerNumberSet.isEmpty()) {
			updated = true;

			for (String dealerNumber : newPartnerDealerNumberSet) {
				BCcDealerEO dealerEO = dealerDAO.findDealer(dealerNumber);
				if (dealerEO == null) {
					dealerEO = new BCcDealerEO();
					dealerEO.setDealerNumber(dealerNumber);

					dealerDAO.insertDealer(dealerEO);
				}

				dealerEO.getDealerPartnershipCollection().add(dealerPartnershipEO);
				dealerPartnershipEO.getDealerCollection().add(dealerEO);
			}
		}

		return updated;
	}
}
