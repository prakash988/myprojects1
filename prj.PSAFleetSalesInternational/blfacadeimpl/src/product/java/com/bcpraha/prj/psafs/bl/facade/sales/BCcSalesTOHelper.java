package com.bcpraha.prj.psafs.bl.facade.sales;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.sales.BCiSalesAnalysisItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCiSaleCarModelOptionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCiSalesAnalysisBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCiSalesDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCigdSaleCarModelOptionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCigdSalesAnalysisBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCigdSalesDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;

/**
 * <p>
 * Title: {@link BCcSalesTOHelper}
 * </p>
 * <p>
 * Description: Sales TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.04.2022 8:34
 */
@Service
public class BCcSalesTOHelper extends BCcCommonTOHelper {

	/* Sales analysis */

	/**
	 * Fills {@link BCiSalesAnalysisBrowseViewOTO}
	 *
	 * @param aSalesAnalysisBrowseViewOTO sales analysis browse view OTO
	 * @param aSalesAnalysisItemList sales analysis browse data
	 * @param aTotalCount total count
	 * @param aSalesAnalysisListExportPermissionLevel permission level
	 * @param aSelectedSalesDataUpdatePermissionLevel permission level
	 * @return filled sales analysis OTO
	 */
	public BCigdSalesAnalysisBrowseViewOTO fillSalesAnalysisBrowseViewOTO(
			BCigdSalesAnalysisBrowseViewOTO aSalesAnalysisBrowseViewOTO,
			List<BCiSalesAnalysisItemOTO> aSalesAnalysisItemList,
			Long aTotalCount,
			BCnPermissionLevel aSalesAnalysisListExportPermissionLevel,
			BCnPermissionLevel aSelectedSalesDataUpdatePermissionLevel) {

		fillBaseDataList(aSalesAnalysisBrowseViewOTO, aSalesAnalysisItemList, aTotalCount);

		aSalesAnalysisBrowseViewOTO.setSalesAnalysisListExportPermissionLevel(aSalesAnalysisListExportPermissionLevel);
		aSalesAnalysisBrowseViewOTO.setSelectedSalesDataUpdatePermissionLevel(aSelectedSalesDataUpdatePermissionLevel);

		return aSalesAnalysisBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiSalesDetailOTO}
	 *
	 * @param aSalesDetailOTO TO to fill
	 * @param aSaleEO sale EO
	 * @param aSalesCarModelOptionList list of sales car model options
	 * @return filled TO
	 */
	public BCigdSalesDetailOTO fillSalesDetailOTO(
			BCigdSalesDetailOTO aSalesDetailOTO,
			BCcSaleEO aSaleEO,
			List<BCiSaleCarModelOptionItemOTO> aSalesCarModelOptionList) {

		BCcCurrencyEO currencyEO = aSaleEO.getMarket().getCurrency();
		aSalesDetailOTO.setSaleId(aSaleEO.getSaleId());
		aSalesDetailOTO.setCurrencySymbol(currencyEO.getCurrencySymbol());
		aSalesDetailOTO.setSalesCarModelOptionList(aSalesCarModelOptionList);

		return aSalesDetailOTO;
	}

	/**
	 * Fills {@link BCiSaleCarModelOptionItemOTO}
	 *
	 * @param aSalesCarModelOptionItemOTO TO to fill
	 * @param aSaleCarModelOptionEO sale car model option EO
	 * @return filled TO
	 */
	public BCigdSaleCarModelOptionItemOTO fillSalesCarModelOptionItemOTO(
			BCigdSaleCarModelOptionItemOTO aSalesCarModelOptionItemOTO,
			BCcSaleCarModelOptionEO aSaleCarModelOptionEO) {

		BCcExternalCarModelOptionEO externalCarModelOptionEO = aSaleCarModelOptionEO.getExternalCarModelOption();

		aSalesCarModelOptionItemOTO.setCarModelOptionType(
				externalCarModelOptionEO != null ? externalCarModelOptionEO.getCarModelOptionType() : null);
		aSalesCarModelOptionItemOTO.setCarModelOptionCode(
				externalCarModelOptionEO != null ? externalCarModelOptionEO.getCarModelOptionCode() : aSaleCarModelOptionEO.getCarModelOptionCode());
		aSalesCarModelOptionItemOTO.setCarModelOptionName(
				externalCarModelOptionEO != null ? externalCarModelOptionEO.getCarModelOptionName() : aSaleCarModelOptionEO.getCarModelOptionCode());
		aSalesCarModelOptionItemOTO.setCataloguePrice(aSaleCarModelOptionEO.getCataloguePrice());
		aSalesCarModelOptionItemOTO.setCataloguePriceIncludingVat(aSaleCarModelOptionEO.getCataloguePriceIncludingVat());
		aSalesCarModelOptionItemOTO.setInvoiceAmount(aSaleCarModelOptionEO.getInvoiceAmount());
		aSalesCarModelOptionItemOTO.setInvoiceAmountIncludingVat(aSaleCarModelOptionEO.getInvoiceAmountIncludingVat());
		aSalesCarModelOptionItemOTO.setDiscount(aSaleCarModelOptionEO.getDiscount());
		aSalesCarModelOptionItemOTO.setDiscountAmount(aSaleCarModelOptionEO.getDiscountAmount());
		aSalesCarModelOptionItemOTO.setDiscountAmountIncludingVat(aSaleCarModelOptionEO.getDiscountAmountIncludingVat());

		return aSalesCarModelOptionItemOTO;
	}

}
