package com.bcpraha.prj.psafs.bl.facade.admin.salesarea;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.to.admin.salesarea.BCiSalesAreaItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiSalesAreaBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiSalesAreaDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCigdSalesAreaBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCigdSalesAreaDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaRelationEO;

/**
 * <p>
 * Title: {@link BCcSalesAreaTOHelper}
 * </p>
 * <p>
 * Description: Sales Area TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 25/06/2021 13:38
 */
@Service
public class BCcSalesAreaTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiSalesAreaBrowseViewOTO}
	 *
	 * @param aSalesAreaBrowseViewOTO sales area browse view OTO
	 * @param aSalesAreaItemList sales area browse data
	 * @param aTotalCount total count
	 * @param aSalesAreaCreationPermissionLevel permission level
	 * @param aSalesAreaListExportPermissionLevel permission level
	 * @return filled sales area OTO
	 */
	public BCigdSalesAreaBrowseViewOTO fillSalesAreaBrowseViewOTO(
			BCigdSalesAreaBrowseViewOTO aSalesAreaBrowseViewOTO,
			List<BCiSalesAreaItemOTO> aSalesAreaItemList,
			Long aTotalCount,
			BCnPermissionLevel aSalesAreaCreationPermissionLevel,
			BCnPermissionLevel aSalesAreaListExportPermissionLevel) {

		fillBaseDataList(aSalesAreaBrowseViewOTO, aSalesAreaItemList, aTotalCount);

		aSalesAreaBrowseViewOTO.setSalesAreaCreationPermissionLevel(aSalesAreaCreationPermissionLevel);
		aSalesAreaBrowseViewOTO.setSalesAreaListExportPermissionLevel(aSalesAreaListExportPermissionLevel);

		return aSalesAreaBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiSalesAreaDetailOTO}
	 *
	 * @param aSalesAreaDetailOTO TO to fill
	 * @param aSalesAreaEO sales area EO
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aBusinessTypeFieldPermissionLevel Permission level
	 * @param aRegionFieldPermissionLevel Permission level
	 * @param aResponsibleUserFieldPermissionLevel Permission level
	 * @param aIsDefaultFieldPermissionLevel Permission level
	 * @param aDealerSalesAreaFieldPermissionLevel Permission level
	 * @param aSalesAreaModificationPermissionLevel Permission level
	 * @param aSalesAreaDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdSalesAreaDetailOTO fillSalesAreaDetailOTO(
			BCigdSalesAreaDetailOTO aSalesAreaDetailOTO,
			BCcSalesAreaEO aSalesAreaEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aBusinessTypeFieldPermissionLevel,
			BCnPermissionLevel aRegionFieldPermissionLevel,
			BCnPermissionLevel aResponsibleUserFieldPermissionLevel,
			BCnPermissionLevel aIsDefaultFieldPermissionLevel,
			BCnPermissionLevel aDealerSalesAreaFieldPermissionLevel,
			BCnPermissionLevel aSalesAreaModificationPermissionLevel,
			BCnPermissionLevel aSalesAreaDeletionPermissionLevel) {

		List<BCiKeyValueOTO<BCcDataId, String>> dealerSalesAreaList = aSalesAreaEO.getSlaveSalesAreaRelationCollection().stream()
				.map(BCcSalesAreaRelationEO::getSlaveSalesArea)
				.map(e -> fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e.getSalesAreaId(), resolveSalesAreaName(e, false)))
				.collect(Collectors.toList());

		BCcRegionEO regionEO = aSalesAreaEO.getRegion();

		BCiKeyValueOTO<BCcDataId, String> responsibleUserOTO = createUserOTO(aSalesAreaEO.getResponsibleUser());

		fillMarketMandantContextAwareOTO(aSalesAreaDetailOTO, aSalesAreaEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);

		aSalesAreaDetailOTO.setSalesAreaId(aSalesAreaEO.getSalesAreaId());
		aSalesAreaDetailOTO.setSalesAreaName(aSalesAreaEO.getSalesAreaName());
		aSalesAreaDetailOTO.setSalesAreaType(aSalesAreaEO.getSalesAreaType());
		aSalesAreaDetailOTO.setBusinessType(aSalesAreaEO.getBusinessType());
		aSalesAreaDetailOTO.setRegionName(regionEO == null ? null : regionEO.getRegionName());
		aSalesAreaDetailOTO.setResponsibleUser(responsibleUserOTO);
		aSalesAreaDetailOTO.setIsDefault(aSalesAreaEO.isDefault());
		aSalesAreaDetailOTO.setDealerSalesAreaList(dealerSalesAreaList);
		aSalesAreaDetailOTO.setChangeTimestamp(aSalesAreaEO.getChangeTimestamp());

		aSalesAreaDetailOTO.setBusinessTypeFieldPermissionLevel(aBusinessTypeFieldPermissionLevel);
		aSalesAreaDetailOTO.setRegionFieldPermissionLevel(aRegionFieldPermissionLevel);
		aSalesAreaDetailOTO.setResponsibleUserFieldPermissionLevel(aResponsibleUserFieldPermissionLevel);
		aSalesAreaDetailOTO.setIsDefaultFieldPermissionLevel(aIsDefaultFieldPermissionLevel);
		aSalesAreaDetailOTO.setDealerSalesAreaFieldPermissionLevel(aDealerSalesAreaFieldPermissionLevel);

		aSalesAreaDetailOTO.setSalesAreaModificationPermissionLevel(aSalesAreaModificationPermissionLevel);
		aSalesAreaDetailOTO.setSalesAreaDeletionPermissionLevel(aSalesAreaDeletionPermissionLevel);

		return aSalesAreaDetailOTO;
	}

	/**
	 * Fills {@link BCiSalesAreaDetailOTO}
	 *
	 * @param aSalesAreaDetailOTO TO to fill
	 * @param aMarketEO market EO
	 * @param aMandantEO mandant EO
	 * @param aSalesAreaType sales area type
	 * @param aMarketFieldPermissionLevel Permission level
	 * @param aMandantFieldPermissionLevel Permission level
	 * @param aBusinessTypeFieldPermissionLevel Permission level
	 * @param aRegionFieldPermissionLevel Permission level
	 * @param aResponsibleUserFieldPermissionLevel Permission level
	 * @param aIsDefaultFieldPermissionLevel Permission level
	 * @param aDealerSalesAreaFieldPermissionLevel Permission level
	 * @param aSalesAreaModificationPermissionLevel Permission level
	 * @param aSalesAreaDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdSalesAreaDetailOTO fillSalesAreaDetailForNewOTO(
			BCigdSalesAreaDetailOTO aSalesAreaDetailOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCnSalesAreaType aSalesAreaType,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel,
			BCnPermissionLevel aBusinessTypeFieldPermissionLevel,
			BCnPermissionLevel aRegionFieldPermissionLevel,
			BCnPermissionLevel aResponsibleUserFieldPermissionLevel,
			BCnPermissionLevel aIsDefaultFieldPermissionLevel,
			BCnPermissionLevel aDealerSalesAreaFieldPermissionLevel,
			BCnPermissionLevel aSalesAreaModificationPermissionLevel,
			BCnPermissionLevel aSalesAreaDeletionPermissionLevel) {

		fillMarketMandantContextAwareOTO(aSalesAreaDetailOTO, aMarketEO, aMandantEO, aMarketFieldPermissionLevel, aMandantFieldPermissionLevel);

		aSalesAreaDetailOTO.setSalesAreaId(null);
		aSalesAreaDetailOTO.setSalesAreaName(null);
		aSalesAreaDetailOTO.setSalesAreaType(aSalesAreaType);
		aSalesAreaDetailOTO.setBusinessType(null);
		aSalesAreaDetailOTO.setRegionName(null);
		aSalesAreaDetailOTO.setResponsibleUser(null);
		aSalesAreaDetailOTO.setIsDefault(false);
		aSalesAreaDetailOTO.setDealerSalesAreaList(Collections.emptyList());
		aSalesAreaDetailOTO.setChangeTimestamp(null);

		aSalesAreaDetailOTO.setBusinessTypeFieldPermissionLevel(aBusinessTypeFieldPermissionLevel);
		aSalesAreaDetailOTO.setRegionFieldPermissionLevel(aRegionFieldPermissionLevel);
		aSalesAreaDetailOTO.setResponsibleUserFieldPermissionLevel(aResponsibleUserFieldPermissionLevel);
		aSalesAreaDetailOTO.setIsDefaultFieldPermissionLevel(aIsDefaultFieldPermissionLevel);
		aSalesAreaDetailOTO.setDealerSalesAreaFieldPermissionLevel(aDealerSalesAreaFieldPermissionLevel);

		aSalesAreaDetailOTO.setSalesAreaModificationPermissionLevel(aSalesAreaModificationPermissionLevel);
		aSalesAreaDetailOTO.setSalesAreaDeletionPermissionLevel(aSalesAreaDeletionPermissionLevel);

		return aSalesAreaDetailOTO;
	}
}
