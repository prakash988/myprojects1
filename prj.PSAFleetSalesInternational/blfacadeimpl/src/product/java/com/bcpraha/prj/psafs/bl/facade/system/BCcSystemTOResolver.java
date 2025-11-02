package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.proxy.HibernateProxyHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdKamDistrictAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdMandantKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdOwnerAssignmentFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiKamDistrictAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCnOwnerAssignmentFilterType;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCcgdKamSalesAreaReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCcgdKamSalesAreaReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCiKamSalesAreaReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCiKamSalesAreaReportItemOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcZipKamDistrictEO;

/**
 * <p>
 * Title: {@link BCcSystemTOResolver}
 * </p>
 * <p>
 * Description: System TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 25. 1. 2014 18:40:00
 */
@Service
public class BCcSystemTOResolver extends BCcCommonTOResolver implements BCiSystemTOResolver {

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	@Override
	public List<BCcMarketEO> getAvailableMarketList(
			BCiMarketCondition aMarketCondition,
			boolean aExcludeInternationalMarket) {

		List<BCcMarketEO> marketList = resolveAvailableMarketList(aMarketCondition, aExcludeInternationalMarket);
		return marketList;
	}

	@Override
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketKeyValueList(
			BCiMarketCondition aMarketCondition,
			boolean aExcludeInternationalMarket) {
		List<BCcMarketEO> marketList = resolveAvailableMarketList(aMarketCondition, aExcludeInternationalMarket);
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = marketList.stream()
				.map(e -> systemTOHelper.createLibraryItemOTO(e))
				.collect(Collectors.toList());
		return keyValueList;
	}

	@Override
	public List<BCiKeyValueOTO<String, String>> getAvailableMarketNameList(
			BCiMarketCondition aMarketCondition,
			boolean aExcludeInternationalMarket) {

		List<BCcMarketEO> marketList = resolveAvailableMarketList(aMarketCondition, aExcludeInternationalMarket);
		List<BCiKeyValueOTO<String, String>> keyValueList = marketList.stream().
				map(e -> systemTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getMarketName(),
						e.getMarketName()))
				.collect(Collectors.toList());

		return keyValueList;
	}

	private List<BCcMarketEO> resolveAvailableMarketList(
			BCiMarketCondition aMarketCondition,
			boolean aExcludeInternationalMarket) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcMarketEO> marketList = systemDAO.getMarketList(
				aMarketCondition.getMarketIdSet(),
				aExcludeInternationalMarket ? false : null,
				null,
				null,
				true);

		return marketList;
	}

	@Override
	public List<BCnMandant> getAvailableMandantList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId) {

		List<BCcMandantEO> mandantEOList = resolveMandantList(aMarketMandantCondition, aMarketId);
		List<BCnMandant> mandantList = mandantEOList.stream()
				.sorted(Comparator.comparing(BCcMandantEO::getMandant))
				.map(BCcMandantEO::getMandant)
				.collect(Collectors.toList());

		return mandantList;
	}

	@Override
	public List<BCiMandantKeyValueOTO> getAvailableMandantKeyValueList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId) {

		List<BCcMandantEO> mandantEOList = resolveMandantList(aMarketMandantCondition, aMarketId);
		List<BCiMandantKeyValueOTO> mandantList = mandantEOList.stream()
				.sorted(Comparator.comparing(BCcMandantEO::getMandant))
				.map(e -> systemTOHelper.fillMandantKeyValueOTO(new BCcgdMandantKeyValueOTO(), e))
				.collect(Collectors.toList());
		return mandantList;
	}

	private List<BCcMandantEO> resolveMandantList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		Set<BCcDataId> mandantIdSet = aMarketMandantCondition.getMarketMandantIdMap().entrySet().stream()
				.filter(e -> aMarketId == null || BCsObjectUtils.objectsEqual(aMarketId, e.getKey()))
				.flatMap(e -> {

					BCcDataId marketId = e.getKey();
					Set<BCcDataId> locMandantIdSet = e.getValue();

					if (locMandantIdSet != null) {
						return locMandantIdSet.stream();
					}

					List<BCcDataId> mandantIdList = systemDAO.getMandantIdList(marketId);
					return mandantIdList.stream();
				})
				.filter(Objects::nonNull)
				.collect(Collectors.toSet());

		List<BCcMandantEO> mandantList = systemDAO.getMandantList(mandantIdSet);
		return mandantList;

	}

	@Override
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePaymentTermLeadTimeTypeList(BCiMarketCondition aMarketCondition) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcPaymentTermLeadTimeTypeEO> paymentTermLeadTimeTypeList = systemDAO.getPaymentTermLeadTimeTypeList(
				aMarketCondition,
				true,
				null,
				null,
				null,
				null);

		BCcPaymentTermLeadTimeTypeEO defaultPaymentTermLeadTimeTypeEO = systemDAO.getDefaultPaymentTermLeadTimeType();
		paymentTermLeadTimeTypeList.add(0, defaultPaymentTermLeadTimeTypeEO);

		List<BCiKeyValueOTO<BCcDataId, String>> libraryItemList = paymentTermLeadTimeTypeList.stream()
				.map(e -> systemTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getPaymentTermLeadTimeTypeId(),
						BCsLocalizator.getText(e.getDatabaseResourceKey())))
				.collect(Collectors.toList());
		return libraryItemList;
	}

	@Override
	public List<BCiKeyValueOTO<String, String>> getAvailableSalesAreaNameList(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCnSalesAreaType> aSalesAreaTypeCollection) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcSalesAreaEO> salesAreaList = systemDAO.getSalesAreaList(
				aMarketMandantCondition,
				null,
				null,
				null,
				aSalesAreaTypeCollection,
				null,
				false,
				false,
				null,
				null,
				null,
				null);

		List<BCiKeyValueOTO<String, String>> keyValueList = salesAreaList.stream().map(e -> systemTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getSalesAreaName(),
						e.getSalesAreaName()))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	public List<BCiKeyValueOTO<String, String>> getAvailableKamDistrictNameList(BCiMarketCondition aMarketCondition) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcKamDistrictEO> kamDistrictList = systemDAO.getKamDistrictList(aMarketCondition, null, null, null, null, null, null, null);

		List<BCiKeyValueOTO<String, String>> keyValueList = kamDistrictList.stream().map(e -> systemTOHelper.fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				e.getKamDistrictName(),
				e.getKamDistrictName())).collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@SuppressWarnings("unchecked")
	public <T extends BCiAreaAssigmentOTO> List<T> getSalesAreaAssigmentList(
			BCcDataId aMarketMandantId,
			Collection<BCnSalesAreaType> aSalesAreaTypeCollection,
			Collection<BCnDealerBusinessType> aBusinessTypeCollection,
			boolean aIncludeUserRole,
			String aSearchPattern) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcSalesAreaEO> salesAreaList = systemDAO.getSalesAreaList(
				null,
				aMarketMandantId,
				null,
				null,
				aSalesAreaTypeCollection,
				null,
				false,
				false,
				null,
				null,
				aSearchPattern, null);
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);
		BCcMarketEO marketEO = marketMandantEO.getMarket();

		Map<BCcUserEO, List<BCcUserRoleEO>> userRoleMap;
		if (aIncludeUserRole) {
			List<BCcDataId> userIdList = salesAreaList.stream()
					.map(BCcSalesAreaEO::getResponsibleUserId)
					.filter(Objects::nonNull)
					.collect(Collectors.toList());

			userRoleMap = systemDAO.getUserRoleMap(userIdList, marketEO.getMarketId());
		}
		else {
			userRoleMap = Collections.emptyMap();
		}

		List<T> list = salesAreaList.stream()
				.sorted(Comparator.comparing(BCcSalesAreaEO::getSalesAreaType)
						.thenComparing(BCcSalesAreaEO::getSalesAreaName))
				.map(aSalesAreaEO -> {
					BCcUserEO userEO = aSalesAreaEO.getResponsibleUser();
					List<BCcUserRoleEO> userRoleList = userRoleMap.get(userEO);
					BCnUserRole userRole = getSalesAreaResponsibleUserRelevantUserRole(userRoleList, marketEO);
					return systemTOHelper.fillSalesAreaAssigmentOTO(new BCcgdSalesAreaAssigmentOTO(), aSalesAreaEO, userEO, userRole);
				})
				.map(e -> (T) e)
				.collect(Collectors.toList());

		return list;
	}

	@Override
	public BCiSalesAreaAssigmentOTO getSalesAreaAssigment(BCcSalesAreaEO aSalesAreaEO, boolean aIncludeUserRole) {

		BCcUserEO userEO = aSalesAreaEO.getResponsibleUser();
		BCnUserRole userRole = null;
		if (userEO != null) {
			userRole = aIncludeUserRole
					? getSalesAreaResponsibleUserRelevantUserRole(userEO.getUserRoleCollection(), aSalesAreaEO.getMarket())
					: null;
		}
		BCiSalesAreaAssigmentOTO salesAreaAssigmentOTO = systemTOHelper.fillSalesAreaAssigmentOTO(
				new BCcgdSalesAreaAssigmentOTO(),
				aSalesAreaEO,
				userEO,
				userRole);
		return salesAreaAssigmentOTO;
	}

	@Override
	public BCnUserRole getSalesAreaResponsibleUserRelevantUserRole(
			Collection<BCcUserRoleEO> aUserRoleCollection,
			BCcMarketEO aMarketEO) {
		BCnUserRole relevantUserRole = getAreaResponsibleUserRelevantUserRole(
				aUserRoleCollection,
				aMarketEO,
				BCnUserRole.NATIONAL_ZONE_MANAGER);
		return relevantUserRole;
	}

	@Override
	@SuppressWarnings("unchecked")
	public <T extends BCiAreaAssigmentOTO> List<T> getKamDistrictAssigmentList(
			BCcDataId aMarketId,
			boolean aIncludeUserRole,
			String aSearchPattern) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcKamDistrictEO> kamDistrictList = systemDAO.getKamDistrictList(null, aMarketId, null, null, null, null, aSearchPattern, null);
		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);

		Map<BCcUserEO, List<BCcUserRoleEO>> userRoleMap;
		if (aIncludeUserRole) {
			List<BCcDataId> userIdList = kamDistrictList.stream()
					.map(BCcKamDistrictEO::getResponsibleUserId)
					.filter(Objects::nonNull)
					.collect(Collectors.toList());
			userRoleMap = systemDAO.getUserRoleMap(userIdList, marketEO.getMarketId());
		}
		else {
			userRoleMap = Collections.emptyMap();
		}

		List<T> list = kamDistrictList.stream()
				.map(aKamDistrictEO -> {
					BCcUserEO userEO = aKamDistrictEO.getResponsibleUser();
					List<BCcUserRoleEO> userRoleList = userRoleMap.get(userEO);
					BCnUserRole userRole = getKamDistrictResponsibleUserRelevantUserRole(userRoleList, marketEO);
					return systemTOHelper.fillKamDistrictAssigmentOTO(new BCcgdKamDistrictAssigmentOTO(), aKamDistrictEO, userEO, userRole);
				})
				.map(e -> (T) e)
				.collect(Collectors.toList());

		return list;
	}

	@Override
	public BCiKamDistrictAssigmentOTO getKamDistrictAssigment(BCcKamDistrictEO aKamDistrictEO, boolean aIncludeUserRole) {

		BCcUserEO userEO = aKamDistrictEO.getResponsibleUser();
		BCcMarketEO marketEO = aKamDistrictEO.getMarket();

		BCnUserRole userRole = null;
		if (userEO != null) {
			userRole = aIncludeUserRole ? getKamDistrictResponsibleUserRelevantUserRole(userEO.getUserRoleCollection(), marketEO) : null;
		}
		BCiKamDistrictAssigmentOTO kamDistrictAssigmentOTO = systemTOHelper.fillKamDistrictAssigmentOTO(
				new BCcgdKamDistrictAssigmentOTO(),
				aKamDistrictEO,
				userEO,
				userRole);
		return kamDistrictAssigmentOTO;
	}

	@Override
	public BCnUserRole getKamDistrictResponsibleUserRelevantUserRole(
			Collection<BCcUserRoleEO> aUserRoleCollection,
			BCcMarketEO aMarketEO) {
		BCnUserRole relevantUserRole;
		if (aMarketEO.isInternationalMarket()) {
			relevantUserRole = BCnUserRole.INTERNATIONAL_KEY_ACCOUNT_MANAGER;
		}
		else {
			relevantUserRole = BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER;
		}
		BCnUserRole userRole = getAreaResponsibleUserRelevantUserRole(aUserRoleCollection, aMarketEO, relevantUserRole);

		return userRole;
	}

	private BCnUserRole getAreaResponsibleUserRelevantUserRole(
			Collection<BCcUserRoleEO> aUserRoleCollection,
			BCcMarketEO aMarketEO,
			BCnUserRole aRelevantUserRole) {
		if (aUserRoleCollection == null) {
			return null;
		}

		BCnUserRole relevantUserRole = null;
		for (BCcUserRoleEO userRoleEO : aUserRoleCollection) {
			if (!aMarketEO.equals(userRoleEO.getMarket())) {
				continue;
			}
			BCnUserRole userRole = userRoleEO.getUserRoleDefinition().getUserRole();
			if (aRelevantUserRole.equals(userRole)) {
				relevantUserRole = userRole;
				break;
			}
			else {
				if (relevantUserRole == null || relevantUserRole.compareTo(userRole) > 0) {
					relevantUserRole = userRole;
				}
			}
		}

		return relevantUserRole;
	}

	@Override
	public BCiOwnerAssignmentFilterOTO getOwnerAssignmentFilter(
			BCiSessionUser aSessionUser,
			BCiOwnerAssignmentFilterITO aOwnerAssignmentFilterITO,
			boolean aUseDefault) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		BCnOwnerAssignmentFilterType defaultFilter = BCnOwnerAssignmentFilterType.resolveDefaultFilter(userRole);

		BCnOwnerAssignmentFilterType filterType;
		BCcUserEO userEO;
		BCiLibraryItemEO ownerAreaEO;
		if (aUseDefault) {
			ownerAreaEO = null;
			if (defaultFilter != null) {
				filterType = defaultFilter;
				userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			}
			else {
				filterType = BCnOwnerAssignmentFilterType.KAM_USER_ROLE;
				userEO = null;
			}
		}
		else {
			filterType = aOwnerAssignmentFilterITO.getFilterType();
			if (filterType == null) {
				throw new IllegalArgumentException("Custome user roler care type is mandatory");
			}
			List<BCnOwnerAssignmentFilterType> filterTypeList = resolveAvailableOwnerAssignmentFilterTypeList(aSessionUser);
			if (!filterTypeList.contains(filterType)) {
				throw new IllegalArgumentException("Unsupported filter type [" + filterType + "]!");
			}

			if (aOwnerAssignmentFilterITO.getOwnerUserId() != null) {
				if (BCnOwnerAssignmentFilterType.KAM_USER_ROLE.equals(filterType) || BCnOwnerAssignmentFilterType.ZM_USER_ROLE.equals(filterType)
						|| BCnOwnerAssignmentFilterType.F2M_USER_ROLE.equals(filterType)) {
					userEO = systemDAO.getUser(aOwnerAssignmentFilterITO.getOwnerUserId(), LockMode.NONE);
					if (filterType.getUserRole() != null) {
						boolean userRoleFound = resolveUserRoleExists(
								aSessionUser.getCurrentMarketId(),
								userEO,
								List.of(filterType.getUserRole()));
						if (!userRoleFound) {
							throw new IllegalArgumentException("The select \"owner\" does not have the correct user role!");
						}
					}
				}
				else {
					throw new IllegalArgumentException("Owner area is not supported for filter type [" + filterType + "]!");
				}
			}
			else {
				userEO = null;
			}

			BCiOwnerAreaData ownerAreaData = resolveOwnerAreaData(filterType, aOwnerAssignmentFilterITO.getOwnerAreaId());
			ownerAreaEO = ownerAreaData.getOwnerArea();
		}

		BCiOwnerAssignmentFilterOTO ownerAssignmentFilterOTO = resolveOwnerAssignmentFilterOTO(filterType, userEO, ownerAreaEO);
		return ownerAssignmentFilterOTO;
	}

	private BCiOwnerAssignmentFilterOTO resolveOwnerAssignmentFilterOTO(
			BCnOwnerAssignmentFilterType aFilterType,
			BCcUserEO aUserEO,
			BCiLibraryItemEO aOwnerAreaEO) {

		BCiKeyValueOTO<BCcDataId, String> ownerUserOTO;
		BCiKeyValueOTO<BCcDataId, String> ownerAreaOTO;
		BCnPermissionLevel ownerUserFiledPermissionLevel;
		BCnPermissionLevel ownerAreaFieldPermissionLevel;
		if (BCnOwnerAssignmentFilterType.ZM_USER_ROLE.equals(aFilterType) || BCnOwnerAssignmentFilterType.F2M_USER_ROLE.equals(aFilterType)
				|| BCnOwnerAssignmentFilterType.KAM_USER_ROLE.equals(aFilterType)) {
			if (aUserEO == null) {
				ownerUserOTO = systemTOHelper.createAllItemKeyValueOTO();
			}
			else {
				ownerUserOTO = systemTOHelper.createUserOTO(aUserEO);
			}
			ownerAreaOTO = null;

			ownerUserFiledPermissionLevel = BCnPermissionLevel.ENABLED;
			ownerAreaFieldPermissionLevel = BCnPermissionLevel.HIDDEN;
		}
		else if (BCnOwnerAssignmentFilterType.ZM_SALES_AREA.equals(aFilterType)
				|| BCnOwnerAssignmentFilterType.F2M_SALES_AREA.equals(aFilterType)
				|| BCnOwnerAssignmentFilterType.KAM_DISTRICT.equals(aFilterType)) {

			if (aOwnerAreaEO == null) {
				ownerAreaOTO = systemTOHelper.createAllItemKeyValueOTO();
			}
			else {
				Class<?> eoClass = HibernateProxyHelper.getClassWithoutInitializingProxy(aOwnerAreaEO);
				if (eoClass.isAssignableFrom(BCcSalesAreaEO.class)) {
					ownerAreaOTO = systemTOHelper.fillOwnerAreaKeyValueOTO(new BCcgdKeyValueOTO<>(), (BCcSalesAreaEO) aOwnerAreaEO);
				}
				else if (eoClass.isAssignableFrom(BCcKamDistrictEO.class)) {
					ownerAreaOTO = systemTOHelper.fillOwnerAreaKeyValueOTO(new BCcgdKeyValueOTO<>(), (BCcKamDistrictEO) aOwnerAreaEO);
				}
				else {
					throw new IllegalArgumentException("Unsupported owner area!");
				}

			}

			ownerUserOTO = null;
			ownerUserFiledPermissionLevel = BCnPermissionLevel.HIDDEN;
			ownerAreaFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		}
		else {
			throw new IllegalArgumentException("Unsupported filter type [" + aFilterType + "]!");
		}

		BCiOwnerAssignmentFilterOTO ownerAssignmentFilterOTO = systemTOHelper.fillOwnerAssignmentFilterOTO(
				new BCcgdOwnerAssignmentFilterOTO(),
				aFilterType,
				ownerUserOTO,
				ownerAreaOTO,
				ownerUserFiledPermissionLevel,
				ownerAreaFieldPermissionLevel);
		return ownerAssignmentFilterOTO;
	}

	@Override
	public List<BCiOwnerAssignmentFilterOTO> getAvailableOwnerAssignmentFilterList(BCiSessionUser aSessionUser) {

		List<BCnOwnerAssignmentFilterType> filterTypeList = resolveAvailableOwnerAssignmentFilterTypeList(aSessionUser);
		List<BCiOwnerAssignmentFilterOTO> availableOwnerAssignmentFilterList = filterTypeList.stream()
				.map(e -> resolveOwnerAssignmentFilterOTO(
						e,
						null,
						null))
				.collect(Collectors.toList());
		return availableOwnerAssignmentFilterList;
	}

	private List<BCnOwnerAssignmentFilterType> resolveAvailableOwnerAssignmentFilterTypeList(BCiSessionUser aSessionUser) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		List<BCnOwnerAssignmentFilterType> filterTypeList;
		if (BCnUserRole.NATIONAL_ZONE_MANAGER.equals(userRole)) {
			filterTypeList = List.of(BCnOwnerAssignmentFilterType.ZM_USER_ROLE, BCnOwnerAssignmentFilterType.ZM_SALES_AREA);
		}
		else if (BCnUserRole.NATIONAL_F2M_LEASER.equals(userRole)) {
			filterTypeList = List.of(BCnOwnerAssignmentFilterType.F2M_USER_ROLE, BCnOwnerAssignmentFilterType.F2M_USER_ROLE);
		}
		else {
			filterTypeList = Arrays.stream(BCnOwnerAssignmentFilterType.values()).collect(Collectors.toList());
		}
		return filterTypeList;
	}

	@Override
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableOwnerAreaList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType, String aSearchPattern) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCiKeyValueOTO<BCcDataId, String>> ownerAreaList;
		if (BCnOwnerAssignmentFilterType.ZM_SALES_AREA.equals(aOwnerAssignmentFilterType)
				|| BCnOwnerAssignmentFilterType.F2M_SALES_AREA.equals(aOwnerAssignmentFilterType)) {

			List<BCnSalesAreaType> salesAreaTypeList;
			if (BCnOwnerAssignmentFilterType.ZM_SALES_AREA.equals(aOwnerAssignmentFilterType)) {
				salesAreaTypeList = List.of(BCnSalesAreaType.ZONE_MANAGER);
			}
			else {
				salesAreaTypeList = List.of(BCnSalesAreaType.F2M);
			}

			List<BCcSalesAreaEO> salesAreaList = systemDAO.getSalesAreaList(
					aMarketMandantCondition,
					null,
					null,
					null,
					salesAreaTypeList,
					null,
					false,
					false,
					null,
					null,
					aSearchPattern, null);
			ownerAreaList = salesAreaList.stream().map(e -> systemTOHelper.fillOwnerAreaKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
					.collect(Collectors.toList());

		}
		else if (BCnOwnerAssignmentFilterType.KAM_DISTRICT.equals(aOwnerAssignmentFilterType)) {
			List<BCcKamDistrictEO> kamDistrictList = systemDAO.getKamDistrictList(
					aMarketMandantCondition,
					null,
					null,
					null,
					null,
					null,
					aSearchPattern,
					null);
			ownerAreaList = kamDistrictList.stream().map(e -> systemTOHelper.fillOwnerAreaKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
					.collect(Collectors.toList());
		}
		else {
			throw new IllegalArgumentException("Unsupported filter type [" + aOwnerAssignmentFilterType + "]!");
		}

		ownerAreaList.add(0, systemTOHelper.createAllItemKeyValueOTO());

		return ownerAreaList;
	}

	@Override
	public List<BCnOwnerAreaType> getAvailableOwnerAreaTypeList() {
		return List.of(BCnOwnerAreaType.KEY_ACCOUNT_MANAGER, BCnOwnerAreaType.ZONE_MANAGER, BCnOwnerAreaType.F2M);
	}

	@Override
	public BCiOwnerAreaData resolveOwnerAreaData(BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType, BCcDataId aOwnerAreaId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcOwnerAreaData ownerAreaData;

		if (aOwnerAreaId != null) {
			if (BCnOwnerAssignmentFilterType.ZM_SALES_AREA.equals(aOwnerAssignmentFilterType)
					|| BCnOwnerAssignmentFilterType.F2M_SALES_AREA.equals(aOwnerAssignmentFilterType)) {
				BCcSalesAreaEO salesAreaEO = systemDAO.getSalesArea(aOwnerAreaId, LockMode.NONE);
				ownerAreaData = new BCcOwnerAreaData(salesAreaEO);
			}
			else if (BCnOwnerAssignmentFilterType.KAM_DISTRICT.equals(aOwnerAssignmentFilterType)) {
				BCcKamDistrictEO kamDistrictEO = systemDAO.getKamDistrict(aOwnerAreaId, LockMode.NONE);
				ownerAreaData = new BCcOwnerAreaData(kamDistrictEO);
			}
			else {
				throw new IllegalArgumentException("Owner area is not supported for [" + aOwnerAssignmentFilterType + "]!");
			}
		}
		else {
			if (BCnOwnerAssignmentFilterType.ZM_USER_ROLE.equals(aOwnerAssignmentFilterType) || BCnOwnerAssignmentFilterType.ZM_SALES_AREA.equals(
					aOwnerAssignmentFilterType)) {
				ownerAreaData = new BCcOwnerAreaData(BCnOwnerAreaType.ZONE_MANAGER);
			}
			else if (BCnOwnerAssignmentFilterType.F2M_USER_ROLE.equals(aOwnerAssignmentFilterType)
					|| BCnOwnerAssignmentFilterType.F2M_SALES_AREA.equals(aOwnerAssignmentFilterType)) {
				ownerAreaData = new BCcOwnerAreaData(BCnOwnerAreaType.F2M);
			}
			else if (BCnOwnerAssignmentFilterType.KAM_USER_ROLE.equals(aOwnerAssignmentFilterType)
					|| BCnOwnerAssignmentFilterType.KAM_DISTRICT.equals(aOwnerAssignmentFilterType)) {
				ownerAreaData = new BCcOwnerAreaData(BCnOwnerAreaType.KEY_ACCOUNT_MANAGER);
			}
			else {
				throw new IllegalArgumentException("Unsupported filter type [" + aOwnerAssignmentFilterType + "]!");
			}
		}

		return ownerAreaData;
	}

	@Override
	public List<BCiKeyValueOTO<BCcDataId, String>> findUsers(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId[] aDealerIds,
			Boolean aIsConfidentialDataAccessible,
			Collection<BCnUserRole> aUserRoleCollection,
			Boolean aActive,
			Boolean aIsResponsibleKamUser,
			Boolean aIsResponsibleZoneManagerUser,
			Boolean aIsResponsibleF2mUser,
			String aSearchPattern) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcUserEO> recordList = systemDAO.getUserList(
				aMarketId,
				aMandantId,
				aDealerIds,
				aIsConfidentialDataAccessible,
				aUserRoleCollection,
				aActive,
				aIsResponsibleKamUser,
				aIsResponsibleZoneManagerUser,
				aIsResponsibleF2mUser,
				null,
				null,
				null,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> userList = new ArrayList<>();
		for (BCcUserEO userEO : recordList) {
			BCiKeyValueOTO<BCcDataId, String> userOTO = systemTOHelper.createUserOTO(userEO);

			userList.add(userOTO);
		}

		return userList;
	}

	@Override
	public BCnUserRole resolveUserRole(BCcDataId aMarketId, BCcDataId aMandantId, BCcUserEO aUserEO) {
		BCnUserRole currentUserRole = systemCoreService.resolveUserRole(aMarketId, aMandantId, aUserEO.getUserId());
		return currentUserRole;
	}

	@Override
	public boolean resolveUserRoleExists(BCcDataId aMarketId, BCcUserEO aUserEO, Collection<BCnUserRole> aUserRoleCollection) {

		boolean userRoleExists = systemCoreService.resolveUserRoleExists(aMarketId, aUserEO.getUserId(), null, aUserRoleCollection);
		return userRoleExists;
	}

	@Override
	public List<BCiFinancingTypeOTO> resolveFinancingTypeList() {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcFinancingTypeEO> financingTypeList = systemDAO.getFinancingTypeList();

		List<BCiFinancingTypeOTO> financingTypeOTOList = new ArrayList<>(financingTypeList.size());
		for (BCcFinancingTypeEO financingTypeEO : financingTypeList) {
			BCigdFinancingTypeOTO financingTypeOTO = systemTOHelper.fillFinancingTypeOTO(new BCcgdFinancingTypeOTO(), financingTypeEO);
			financingTypeOTOList.add(financingTypeOTO);
		}

		return financingTypeOTOList;
	}

	@Override
	public BCiSystemMessageOTO resolveSystemMessage(BCiSessionUser aSessionUser) {
		return null;

//		BCiDaoManager daoManager = getDaoManager();
//		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
//
//		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
//
//		List<BCcSystemMessageEO> systemMessageList = systemDAO.getSystemMessageList(aSessionUser.getCurrentMandantId(), true);
//		if (systemMessageList.isEmpty()) {
//			return null;
//		}
//
//		BCiSystemMessageOTO systemMessageOTO = null;
//
//		for (BCcSystemMessageEO systemMessageEO : systemMessageList) {
//			BCcUserSystemMessageEO userSystemMessageEO = systemDAO.findUserSystemMessage(
//					systemMessageEO.getSystemMessageId(),
//					aSessionUser.getUserId());
//			if (userSystemMessageEO != null) {
//				continue;
//			}
//
//			Collection<BCcSystemMessageUserRoleEO> systemMessageUserRoleCollection = systemMessageEO.getSystemMessageUserRoleCollection();
//			if (!systemMessageUserRoleCollection.isEmpty()) {
//				boolean found = false;
//				for (BCcSystemMessageUserRoleEO systemMessageUserRoleEO : systemMessageUserRoleCollection) {
//					BCcUserRoleDefinitionEO userRoleDefinitionEO = systemMessageUserRoleEO.getUserRoleDefinition();
//					if (BCsObjectUtils.objectsEqual(currentUserRole, userRoleDefinitionEO.getUserRole())) {
//						found = true;
//						break;
//					}
//				}
//				if (!found) {
//					continue;
//				}
//			}
//
//			if (systemMessageOTO != null) {
//				throw new IllegalStateException("Only one system message can be active!");
//			}
//
//			systemMessageOTO = systemTOHelper.fillSystemMessageOTO(new BCcgdSystemMessageOTO(), systemMessageEO);
//		}
//
//		return systemMessageOTO;
	}

	@Override
	public BCiKamSalesAreaReportDataOTO resolveKamSalesAreaReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		List<BCcKamDistrictEO> kamDistrictList = systemDAO.getKamDistrictList(
				null,
				aMarketId == null ? aSessionUser.getCurrentMarketId() : aMarketId,
				null,
				null,
				null,
				null,
				null,
				null);

		List<BCiKamSalesAreaReportItemOTO> kamSalesAreaReportItemList = new ArrayList<>();

		for (BCcKamDistrictEO kamDistrictEO : kamDistrictList) {
			String zipAssigmentRule = resolveZipAssigmentRule(kamDistrictEO.getZipKamDistrictCollection());

			if (zipAssigmentRule == null) {
				continue;
			}

			BCiKamSalesAreaReportItemOTO kamSalesAreaReportItemOTO = systemTOHelper.fillKamSalesAreaReportItemOTO(
					new BCcgdKamSalesAreaReportItemOTO(),
					zipAssigmentRule,
					kamDistrictEO);

			kamSalesAreaReportItemList.add(kamSalesAreaReportItemOTO);
		}

		BCiKamSalesAreaReportDataOTO kamSalesAreaReportDataOTO = systemTOHelper.fillKamSalesAreaReportDataOTO(
				new BCcgdKamSalesAreaReportDataOTO(),
				kamSalesAreaReportItemList,
				currentDate);

		return kamSalesAreaReportDataOTO;
	}

	private String resolveZipAssigmentRule(Collection<BCcZipKamDistrictEO> aZipKamDistrictCollection) {
		if (aZipKamDistrictCollection.isEmpty()) {
			return null;
		}

		StringBuilder sb = new StringBuilder();
		AtomicBoolean includeAdditionalText = new AtomicBoolean(false);

		aZipKamDistrictCollection.stream()
				.sorted(Comparator.comparing(BCcZipKamDistrictEO::isIncluded).reversed())
				.sorted(Comparator.comparing(BCcZipKamDistrictEO::getZipRule))
				.forEach(aZipDistrictEO -> {
					String zipRule = aZipDistrictEO.getZipRule();
					if (zipRule == null) {
						return;
					}
					if (includeAdditionalText.get()) {
						String additionText = aZipDistrictEO.isIncluded()
								? BCsLocalizator.getText(BCrgPSAFSBundle.SYSTEM_FACADE_ZIPSALESAREAISINCLUDED)
								: BCsLocalizator.getText(BCrgPSAFSBundle.SYSTEM_FACADE_ZIPSALESAREAISNOTINCLUDED);
						sb.append(additionText).append(" ");
					}
					else {
						includeAdditionalText.set(true);
					}
					sb.append(StringUtils.rightPad(zipRule, 5, "x")).append(" ");
				});

		return sb.toString();
	}

	private static final class BCcOwnerAreaData implements BCiOwnerAreaData {

		private final BCcDataId salesAreaId;
		private final BCcDataId kamDistrictId;
		private final BCnOwnerAreaType ownerAreaType;
		private final BCiLibraryItemEO ownerArea;
		private final BCnMandant mandant;

		private BCcOwnerAreaData(BCnOwnerAreaType aOwnerAreaType) {
			ownerAreaType = aOwnerAreaType;
			salesAreaId = null;
			kamDistrictId = null;
			ownerArea = null;
			mandant = null;
		}

		private BCcOwnerAreaData(BCcSalesAreaEO aSalesAreaEO) {
			kamDistrictId = null;
			salesAreaId = aSalesAreaEO.getSalesAreaId();
			ownerAreaType = aSalesAreaEO.getSalesAreaType().getOwnerAreaType();
			ownerArea = aSalesAreaEO;
			mandant = aSalesAreaEO.getMandant().getMandant();
		}

		private BCcOwnerAreaData(BCcKamDistrictEO aKamDistrictEO) {
			kamDistrictId = aKamDistrictEO.getKamDistrictId();
			salesAreaId = null;
			ownerAreaType = BCnOwnerAreaType.KEY_ACCOUNT_MANAGER;
			ownerArea = aKamDistrictEO;
			mandant = null;
		}

		@Override
		public BCcDataId getSalesAreaId() {
			return salesAreaId;
		}

		@Override
		public BCcDataId getKamDistrictId() {
			return kamDistrictId;
		}

		@Override
		public BCnOwnerAreaType getOwnerAreaType() {
			return ownerAreaType;
		}

		@Override
		public BCiLibraryItemEO getOwnerArea() {
			return ownerArea;
		}

		@Override
		public BCnMandant getMandant() {
			return mandant;
		}
	}

}
