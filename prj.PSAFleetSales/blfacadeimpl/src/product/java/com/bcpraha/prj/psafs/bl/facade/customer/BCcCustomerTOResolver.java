package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.ArrayUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdGroupedKeyValueOTO;
import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiGroupedKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaResponsibilityType;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdOtherMandantDataLinkOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinkOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCcgdVehicleSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCcgdVehicleSegmentValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiVehicleSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiVehicleSegmentValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerTOResolver}
 * </p>
 * <p>
 * Description: Document TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 163 $
 * @date 19.3.2013 22:07:30
 */
@Service
public class BCcCustomerTOResolver extends BCcCommonTOResolver implements BCiCustomerTOResolver {

	@Autowired
	private BCcCustomerTOHelper customerTOHelper;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Override
	public List<BCiCustomerKeyValueOTO> findCustomers(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			BCnCustomerRelationType[] aCustomerRelationTypes,
			BCcDataId[] aExcludedCustomerIds,
			BCcDataId aCustomerClassificationId,
			Date aLastCustomerContractMinimalDate,
			String aSearchPattern,
			boolean aWriteableAccess) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId mandantId;
		BCnMandant mandant;
		if (aMandant == null) {
			mandantId = aSessionUser.getCurrentMandantId();
			mandant = aSessionUser.getCurrentMandant();
		}
		else {
			BCiSystemDAO systemDAO = daoManager.getSystemDAO();
			BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);
			mandantId = mandantEO.getMandantId();
			mandant = mandantEO.getMandant();
		}

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				aSessionUser,
				mandant,
				aWriteableAccess);

		BCcDataId[] excludedCustomerIds = ArrayUtils.addAll(
				aExcludedCustomerIds,
				customerSecurityCondition.getExcludedCustomerIds());

		List<BCcCustomerEO> recordList = customerDAO.resolveCustomerList(
				mandantId,
				customerSecurityCondition.getDealerIds(),
				customerSecurityCondition.getIsDealerBroker(),
				excludedCustomerIds,
				null,
				customerSecurityCondition.getCustomerDealerConditions(),
				null,
				aCustomerRelationTypes,
				null,
				aCustomerClassificationId,
				null,
				null,
				null,
				aLastCustomerContractMinimalDate,
				null,
				aSearchPattern);

		List<BCiCustomerKeyValueOTO> customerList = new ArrayList<>();
		for (BCcCustomerEO customerEO : recordList) {

			BCiCustomerKeyValueOTO keyValueOTO = customerTOHelper.fillCustomerKeyValueOTO(new BCcgdCustomerKeyValueOTO(), customerEO);

			customerList.add(keyValueOTO);
		}

		return customerList;
	}

	@Override
	public List<BCiKeyValueOTO<BCcDataId, String>> findCustomerPersons(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			String aSearchPattern,
			boolean aWriteableAccess) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId mandantId;
		BCnMandant mandant;
		if (aMandant == null) {
			mandantId = aSessionUser.getCurrentMandantId();
			mandant = aSessionUser.getCurrentMandant();
		}
		else {
			BCiSystemDAO systemDAO = daoManager.getSystemDAO();
			BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);
			mandantId = mandantEO.getMandantId();
			mandant = mandantEO.getMandant();
		}

		BCiCustomerSecurityCondition customerSecurityCondition = customerSecurityResolver.resolveCustomerSecurityCondition(
				aSessionUser,
				mandant,
				aWriteableAccess);

		List<BCcCustomerPersonEO> recordList = customerDAO.resolveCustomerPersonList(
				mandantId,
				customerSecurityCondition.getDealerIds(),
				customerSecurityCondition.getIsDealerBroker(),
				customerSecurityCondition.getExcludedCustomerIds(),
				customerSecurityCondition.getCustomerDealerConditions(),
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
				null,
				null,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> customerPersonList = new ArrayList<>();
		for (BCcCustomerPersonEO customerPersonEO : recordList) {

			BCcCustomerEO customerEO = customerPersonEO.getCustomer();

			String customerPersonValue = customerEO.getCustomerName() + ", "
					+ BCsCommonUtils.resolveDisplayName(customerPersonEO.getFirstName(), customerPersonEO.getLastName());

			BCiKeyValueOTO<BCcDataId, String> keyValueOTO = customerTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					customerPersonEO.getCustomerPersonId(),
					customerPersonValue);

			customerPersonList.add(keyValueOTO);
		}

		return customerPersonList;
	}

	@Override
	public List<BCiGroupedKeyValueOTO<BCcDataId, String>> getCustomerBranchList(BCiSessionUser aSessionUser, Boolean aActive) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		List<BCcCustomerBranchEO> customerBranchList = customerDAO.getCustomerBranchList(aSessionUser.getCurrentMandantId(), aActive);
		List<BCiGroupedKeyValueOTO<BCcDataId, String>> keyValueList = new ArrayList<>();
		for (BCcCustomerBranchEO customerBranchEO : customerBranchList) {
			BCiGroupedKeyValueOTO<BCcDataId, String> keyValueOTO = customerTOHelper.fillGroupedKeyValueOTO(
					new BCcgdGroupedKeyValueOTO<>(),
					customerBranchEO.getCustomerBranchGroup().getCustomerBranchGroupName(),
					customerBranchEO.getCustomerBranchId(),
					customerBranchEO.getCustomerBranchName());
			keyValueList.add(keyValueOTO);
		}

		return keyValueList;
	}

	@Override
	public BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> getOtherMandantCustomerLinks(BCiSessionUser aSessionUser, BCcDataId aCustomerId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCnPermissionLevel customerOtherMandantViewingPermissionLevel = customerSecurityResolver.resolveCustomerOtherMandantViewingPermissionLevel(
				aSessionUser,
				aCustomerId);

		List<BCiOtherMandantDataLinkOTO<BCiCustomerInfoOTO>> otherMandantCustomerLinkList = new ArrayList<>();

		if (BCnPermissionLevel.ENABLED.equals(customerOtherMandantViewingPermissionLevel)) {
			List<BCcCustomerEO> linkedCustomerList = customerDAO.getLinkedCustomerList(aCustomerId);
			if (linkedCustomerList.isEmpty()) {
				throw new BCxDataNotFoundException("The linked customer was not found!");
			}

			for (BCcCustomerEO linkedCustomerEO : linkedCustomerList) {

				BCcDataId linkedCustomerId = linkedCustomerEO.getCustomerId();
				BCnMandant linkedMandant = linkedCustomerEO.getMandant().getMandant();
				String linkedCustomerLabel = BCsCommonUtils.resolveCustomerNameAndNumber(
						linkedCustomerEO.getCustomerName(),
						linkedCustomerEO.getBusinessCustomerNumber());

				BCcUserEO linkedSalesAreaResponsibleKamUserEO = findSalesAreaResponsibleKamUser(linkedCustomerEO);
				BCcUserEO linkedSalesAreaResponsibleB2bUserEO = findSalesAreaResponsibleB2bUser(linkedCustomerEO);

				BCiCustomerInfoOTO linkedCustomerInfoOTO = customerTOHelper.fillCustomerInfoOTO(
						new BCcgdCustomerInfoOTO(),
						linkedCustomerEO,
						linkedSalesAreaResponsibleKamUserEO,
						linkedSalesAreaResponsibleB2bUserEO);

				BCiOtherMandantDataLinkOTO<BCiCustomerInfoOTO> otherMandantCustomerLinkOTO = customerTOHelper.fillOtherMandantDataLinkOTO(
						new BCcgdOtherMandantDataLinkOTO<>(),
						aSessionUser,
						linkedCustomerId,
						linkedCustomerLabel,
						linkedCustomerInfoOTO,
						linkedMandant,
						customerOtherMandantViewingPermissionLevel);

				otherMandantCustomerLinkList.add(otherMandantCustomerLinkOTO);
			}
		}

		BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> otherMandantCustomerLinksOTO = customerTOHelper.fillOtherMandantDataLinksOTO(
				new BCcgdOtherMandantDataLinksOTO<>(),
				otherMandantCustomerLinkList,
				customerOtherMandantViewingPermissionLevel);

		return otherMandantCustomerLinksOTO;
	}

	/**
	 * Resolves customer vehicle segment data
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerEO Customer data
	 * @return vehicle segment data
	 */
	@Override
	public BCcCustomerVehicleSegmentData resolveCustomerVehicleSegmentData(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		Map<BCcVehicleSegmentEO, BCcCustomerVehicleSegmentEO> customerVehicleSegmentMap;
		if (aCustomerEO == null) {
			customerVehicleSegmentMap = Collections.emptyMap();
		}
		else {
			Collection<BCcCustomerVehicleSegmentEO> customerVehicleSegmentCollection = aCustomerEO.getCustomerVehicleSegmentCollection();
			customerVehicleSegmentMap = new HashMap<>(customerVehicleSegmentCollection.size());
			for (BCcCustomerVehicleSegmentEO customerVehicleSegmentEO : customerVehicleSegmentCollection) {
				customerVehicleSegmentMap.put(customerVehicleSegmentEO.getVehicleSegment(), customerVehicleSegmentEO);
			}
		}

		List<BCcVehicleSegmentEO> vehicleSegmentList = carDAO.resolveVehicleSegmentList(aSessionUser.getCurrentMandantId(), false);

		List<BCiVehicleSegmentItemOTO> vehicleSegmentItemList = new ArrayList<>(vehicleSegmentList.size());
		BCiVehicleSegmentValueOTO estimatedVehicleCountOTO = null;
		Integer totalVehicleCount = null;
		Integer mandantVehicleCount = null;

		for (BCcVehicleSegmentEO vehicleSegmentEO : vehicleSegmentList) {
			BCcCustomerVehicleSegmentEO customerVehicleSegmentEO = customerVehicleSegmentMap.get(vehicleSegmentEO);

			if ((!vehicleSegmentEO.isActive()) && (customerVehicleSegmentEO == null)) {
				continue;
			}

			if (vehicleSegmentEO.isEstimatedTotal()) {
				estimatedVehicleCountOTO = customerTOHelper.fillVehicleSegmentValueOTO(new BCcgdVehicleSegmentValueOTO(), customerVehicleSegmentEO);
			}
			else {
				if (customerVehicleSegmentEO != null) {
					totalVehicleCount = BCsCommonUtils.sumIntegers(totalVehicleCount, customerVehicleSegmentEO.getTotalVehicleCount());
					mandantVehicleCount = BCsCommonUtils.sumIntegers(mandantVehicleCount, customerVehicleSegmentEO.getMandantVehicleCount());
				}

				BCiVehicleSegmentItemOTO vehicleSegmentItemOTO = customerTOHelper.fillVehicleSegmentItemOTO(
						new BCcgdVehicleSegmentItemOTO(),
						vehicleSegmentEO,
						customerVehicleSegmentEO);
				vehicleSegmentItemList.add(vehicleSegmentItemOTO);
			}
		}

		if (estimatedVehicleCountOTO == null) {
			throw new IllegalStateException("The estimated total value hasn't been found!");
		}

		BCiVehicleSegmentValueOTO totalVehicleCountOTO = customerTOHelper.fillVehicleSegmentValueOTO(
				new BCcgdVehicleSegmentValueOTO(),
				totalVehicleCount,
				mandantVehicleCount);

		return new BCcCustomerVehicleSegmentData(vehicleSegmentItemList, totalVehicleCountOTO, estimatedVehicleCountOTO);
	}

	@Override
	public BCcUserEO findSalesAreaResponsibleKamUser(BCcCustomerEO aCustomerEO) {

		BCcDataId finalKamSalesAreaId = aCustomerEO.getFinalKamSalesAreaId();
		if (finalKamSalesAreaId == null) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO salesAreaResponsibleKamUserEO = systemDAO.findResponsibleUserForSalesArea(
				aCustomerEO.getMandantId(),
				finalKamSalesAreaId,
				BCnSalesAreaResponsibilityType.KEY_ACCOUNT_MANAGER);

		return salesAreaResponsibleKamUserEO;
	}

	@Override
	public BCcUserEO findSalesAreaResponsibleB2bUser(BCcCustomerEO aCustomerEO) {

		BCcDataId dealerSalesAreaId = aCustomerEO.getDealerSalesAreaId();
		if (dealerSalesAreaId == null) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO salesAreaResponsibleB2bUserEO = systemDAO.findResponsibleUserForSalesArea(
				aCustomerEO.getMandantId(),
				dealerSalesAreaId,
				BCnSalesAreaResponsibilityType.B2B_SMALL_FLEET);

		return salesAreaResponsibleB2bUserEO;
	}
}
