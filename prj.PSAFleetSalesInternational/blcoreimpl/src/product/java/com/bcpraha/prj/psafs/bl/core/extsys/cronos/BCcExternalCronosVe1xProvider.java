package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCcCronosVe1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCronosVe1x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosVe1xEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosVe1xProvider}
 * </p>
 * <p>
 * Description: Cronos VE1X provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2021 15:48
 */
@Component
public class BCcExternalCronosVe1xProvider extends BCcExternalCronosCommonImportProvider<BCiCronosVe1x> {

	private static final Map<String, Function<BCiCronosVe1x, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiCronosVe1x, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiCronosVe1x::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiCronosVe1x::getMandantCode);
		map.put(
				BCcgEntityMetadata.CRONOS_VE1X_EO.CAR,
				BCiCronosVe1x::getCar);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiCronosVe1x, Object>> getMandatoryFieldMap(BCiCronosVe1x aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiCronosVe1x aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCronosVe1xEO cronosVe1xEO = cronosDAO.findCronosVe1x(aMarketMandantId, aImportData.getCar());
		if (cronosVe1xEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			cronosVe1xEO = new BCcCronosVe1xEO();
			cronosVe1xEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, cronosVe1xEO, aExternalSystemLogEO);

			validateAndInsert(cronosVe1xEO, aDataIdent, cronosDAO::insertCronosVe1x, aImportResultContext, aImportResult);
		}
		else if (validateExportDate(cronosVe1xEO.getDateExtraction(), aImportData, aDataIdent, aImportResultContext, aImportResult)) {
			fillData(aImportData, cronosVe1xEO, aExternalSystemLogEO);
			validateUpdate(cronosVe1xEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiCronosVe1x aSource, BCcCronosVe1xEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, false);
		isChanged = updateValue(aSource.getCaf(), aTargetEO.getCaf(), aTargetEO::setCaf, isChanged);
		isChanged = updateValue(aSource.getDateAnnulation(), aTargetEO.getDateAnnulation(), aTargetEO::setDateAnnulation, isChanged);
		isChanged = updateValue(aSource.getCar(), aTargetEO.getCar(), aTargetEO::setCar, isChanged);
		isChanged = updateValue(aSource.getVin(), aTargetEO.getVin(), aTargetEO::setVin, isChanged);
		isChanged = updateValue(aSource.getPosLog(), aTargetEO.getPosLog(), aTargetEO::setPosLog, isChanged);
		isChanged = updateValue(aSource.getPosLogSimpl(), aTargetEO.getPosLogSimpl(), aTargetEO::setPosLogSimpl, isChanged);
		isChanged = updateValue(aSource.getTitre(), aTargetEO.getTitre(), aTargetEO::setTitre, isChanged);
		isChanged = updateValue(aSource.getTitreEcModif(), aTargetEO.getTitreEcModif(), aTargetEO::setTitreEcModif, isChanged);
		isChanged = updateValue(aSource.getRefLoc(), aTargetEO.getRefLoc(), aTargetEO::setRefLoc, isChanged);
		isChanged = updateValue(aSource.getNre(), aTargetEO.getNre(), aTargetEO::setNre, isChanged);
		isChanged = updateValue(aSource.getAttributsGestion(), aTargetEO.getAttributsGestion(), aTargetEO::setAttributsGestion, isChanged);
		isChanged = updateValue(aSource.getNumMoteur(), aTargetEO.getNumMoteur(), aTargetEO::setNumMoteur, isChanged);
		isChanged = updateValue(aSource.getHomologue(), aTargetEO.getHomologue(), aTargetEO::setHomologue, isChanged);
		isChanged = updateValue(aSource.getContremarque(), aTargetEO.getContremarque(), aTargetEO::setContremarque, isChanged);
		isChanged = updateValue(aSource.getServiceResp(), aTargetEO.getServiceResp(), aTargetEO::setServiceResp, isChanged);
		isChanged = updateValue(aSource.getPeriodeImputation(), aTargetEO.getPeriodeImputation(), aTargetEO::setPeriodeImputation, isChanged);
		isChanged = updateValue(aSource.getUp(), aTargetEO.getUp(), aTargetEO::setUp, isChanged);
		isChanged = updateValue(aSource.getCrise(), aTargetEO.getCrise(), aTargetEO::setCrise, isChanged);
		isChanged = updateValue(aSource.getDatePrevExtr(), aTargetEO.getDatePrevExtr(), aTargetEO::setDatePrevExtr, isChanged);
		isChanged = updateValue(aSource.getDateExtr(), aTargetEO.getDateExtr(), aTargetEO::setDateExtr, isChanged);
		isChanged = updateValue(aSource.getDatePrevRep(), aTargetEO.getDatePrevRep(), aTargetEO::setDatePrevRep, isChanged);
		isChanged = updateValue(aSource.getDateRep(), aTargetEO.getDateRep(), aTargetEO::setDateRep, isChanged);
		isChanged = updateValue(aSource.getDateEfer(), aTargetEO.getDateEfer(), aTargetEO::setDateEfer, isChanged);
		isChanged = updateValue(aSource.getDateSmon(), aTargetEO.getDateSmon(), aTargetEO::setDateSmon, isChanged);
		isChanged = updateValue(aSource.getDateProd(), aTargetEO.getDateProd(), aTargetEO::setDateProd, isChanged);
		isChanged = updateValue(aSource.getAnoCarter(), aTargetEO.getAnoCarter(), aTargetEO::setAnoCarter, isChanged);
		isChanged = updateValue(aSource.getDateEcomPrev(), aTargetEO.getDateEcomPrev(), aTargetEO::setDateEcomPrev, isChanged);
		isChanged = updateValue(aSource.getDateEcom(), aTargetEO.getDateEcom(), aTargetEO::setDateEcom, isChanged);
		isChanged = updateValue(aSource.getDatePrevMadPays(), aTargetEO.getDatePrevMadPays(), aTargetEO::setDatePrevMadPays, isChanged);
		isChanged = updateValue(aSource.getDateMadPays(), aTargetEO.getDateMadPays(), aTargetEO::setDateMadPays, isChanged);
		isChanged = updateValue(aSource.getExpDirecte(), aTargetEO.getExpDirecte(), aTargetEO::setExpDirecte, isChanged);
		isChanged = updateValue(aSource.getDateArriveeParc(), aTargetEO.getDateArriveeParc(), aTargetEO::setDateArriveeParc, isChanged);
		isChanged = updateValue(aSource.getParc(), aTargetEO.getParc(), aTargetEO::setParc, isChanged);
		isChanged = updateValue(aSource.getAvarie(), aTargetEO.getAvarie(), aTargetEO::setAvarie, isChanged);
		isChanged = updateValue(aSource.getDateSortieParc(), aTargetEO.getDateSortieParc(), aTargetEO::setDateSortieParc, isChanged);
		isChanged = updateValue(aSource.getTransportHorsZone(), aTargetEO.getTransportHorsZone(), aTargetEO::setTransportHorsZone, isChanged);
		isChanged = updateValue(aSource.getDateAadPrev(), aTargetEO.getDateAadPrev(), aTargetEO::setDateAadPrev, isChanged);
		isChanged = updateValue(aSource.getDateAadT(), aTargetEO.getDateAadT(), aTargetEO::setDateAadT, isChanged);
		isChanged = updateValue(aSource.getLieuAadTPsv(), aTargetEO.getLieuAadTPsv(), aTargetEO::setLieuAadTPsv, isChanged);
		isChanged = updateValue(aSource.getLieuAadTOccu(), aTargetEO.getLieuAadTOccu(), aTargetEO::setLieuAadTOccu, isChanged);
		isChanged = updateValue(aSource.getAvarieAadT(), aTargetEO.getAvarieAadT(), aTargetEO::setAvarieAadT, isChanged);
		isChanged = updateValue(aSource.getReserveAadT(), aTargetEO.getReserveAadT(), aTargetEO::setReserveAadT, isChanged);
		isChanged = updateValue(aSource.getDateAadC(), aTargetEO.getDateAadC(), aTargetEO::setDateAadC, isChanged);
		isChanged = updateValue(aSource.getLieuAadCPsv(), aTargetEO.getLieuAadCPsv(), aTargetEO::setLieuAadCPsv, isChanged);
		isChanged = updateValue(aSource.getLieuAadCOccu(), aTargetEO.getLieuAadCOccu(), aTargetEO::setLieuAadCOccu, isChanged);
		isChanged = updateValue(aSource.getAvarieAadC(), aTargetEO.getAvarieAadC(), aTargetEO::setAvarieAadC, isChanged);
		isChanged = updateValue(aSource.getReserveAadC(), aTargetEO.getReserveAadC(), aTargetEO::setReserveAadC, isChanged);
		isChanged = updateValue(aSource.getCodeAgios(), aTargetEO.getCodeAgios(), aTargetEO::setCodeAgios, isChanged);
		isChanged = updateValue(aSource.getSd(), aTargetEO.getSd(), aTargetEO::setSd, isChanged);
		isChanged = updateValue(aSource.getDateEntreeSd(), aTargetEO.getDateEntreeSd(), aTargetEO::setDateEntreeSd, isChanged);
		isChanged = updateValue(aSource.getCodeReserve(), aTargetEO.getCodeReserve(), aTargetEO::setCodeReserve, isChanged);
		isChanged = updateValue(aSource.getDateModifReserve(), aTargetEO.getDateModifReserve(), aTargetEO::setDateModifReserve, isChanged);
		isChanged = updateValue(aSource.getDescMiseEnSd(), aTargetEO.getDescMiseEnSd(), aTargetEO::setDescMiseEnSd, isChanged);
		isChanged = updateValue(aSource.getBlcQual(), aTargetEO.getBlcQual(), aTargetEO::setBlcQual, isChanged);
		isChanged = updateValue(aSource.getNumDossierQual(), aTargetEO.getNumDossierQual(), aTargetEO::setNumDossierQual, isChanged);
		isChanged = updateValue(aSource.getDatePrevDeblcQual(), aTargetEO.getDatePrevDeblcQual(), aTargetEO::setDatePrevDeblcQual, isChanged);
		isChanged = updateValue(aSource.getDateDeblcQual(), aTargetEO.getDateDeblcQual(), aTargetEO::setDateDeblcQual, isChanged);
		isChanged = updateValue(aSource.getDateOe2(), aTargetEO.getDateOe2(), aTargetEO::setDateOe2, isChanged);
		isChanged = updateValue(aSource.getOe1Fige(), aTargetEO.getOe1Fige(), aTargetEO::setOe1Fige, isChanged);
		isChanged = updateValue(aSource.getOe2Fige(), aTargetEO.getOe2Fige(), aTargetEO::setOe2Fige, isChanged);
		isChanged = updateValue(aSource.getDateMadPdv(), aTargetEO.getDateMadPdv(), aTargetEO::setDateMadPdv, isChanged);
		isChanged = updateValue(aSource.getIndAdOe2NonVn(), aTargetEO.getIndAdOe2NonVn(), aTargetEO::setIndAdOe2NonVn, isChanged);
		isChanged = updateValue(aSource.getDatePrevPkStock(), aTargetEO.getDatePrevPkStock(), aTargetEO::setDatePrevPkStock, isChanged);
		isChanged = updateValue(aSource.getParcStock(), aTargetEO.getParcStock(), aTargetEO::setParcStock, isChanged);
		isChanged = updateValue(aSource.getDateArrPkStock(), aTargetEO.getDateArrPkStock(), aTargetEO::setDateArrPkStock, isChanged);
		isChanged = updateValue(aSource.getDateCallOff(), aTargetEO.getDateCallOff(), aTargetEO::setDateCallOff, isChanged);
		isChanged = updateValue(aSource.getUserCallOff(), aTargetEO.getUserCallOff(), aTargetEO::setUserCallOff, isChanged);
		isChanged = updateValue(aSource.getOe3Fige(), aTargetEO.getOe3Fige(), aTargetEO::setOe3Fige, isChanged);
		isChanged = updateValue(aSource.getDateModifCallOff(), aTargetEO.getDateModifCallOff(), aTargetEO::setDateModifCallOff, isChanged);
		isChanged = updateValue(aSource.getUserModifCallOff(), aTargetEO.getUserModifCallOff(), aTargetEO::setUserModifCallOff, isChanged);
		isChanged = updateValue(aSource.getDateArriveeSouh(), aTargetEO.getDateArriveeSouh(), aTargetEO::setDateArriveeSouh, isChanged);
		isChanged = updateValue(aSource.getDateSortiePkStock(), aTargetEO.getDateSortiePkStock(), aTargetEO::setDateSortiePkStock, isChanged);
		isChanged = updateValue(aSource.getAdLivSouhPsv(), aTargetEO.getAdLivSouhPsv(), aTargetEO::setAdLivSouhPsv, isChanged);
		isChanged = updateValue(aSource.getAdLivSouhOccu(), aTargetEO.getAdLivSouhOccu(), aTargetEO::setAdLivSouhOccu, isChanged);
		isChanged = updateValue(aSource.getIndAdOe3NonVn(), aTargetEO.getIndAdOe3NonVn(), aTargetEO::setIndAdOe3NonVn, isChanged);
		isChanged = updateValue(aSource.getDateVente(), aTargetEO.getDateVente(), aTargetEO::setDateVente, isChanged);
		isChanged = updateValue(aSource.getDateAnnulVente(), aTargetEO.getDateAnnulVente(), aTargetEO::setDateAnnulVente, isChanged);
		isChanged = updateValue(aSource.getDdg(), aTargetEO.getDdg(), aTargetEO::setDdg, isChanged);
		isChanged = updateValue(aSource.getDateImmat(), aTargetEO.getDateImmat(), aTargetEO::setDateImmat, isChanged);
		isChanged = updateValue(aSource.getNumImmat(), aTargetEO.getNumImmat(), aTargetEO::setNumImmat, isChanged);
		isChanged = updateValue(aSource.getDateDeclaRevente(), aTargetEO.getDateDeclaRevente(), aTargetEO::setDateDeclaRevente, isChanged);
		isChanged = updateValue(aSource.getDateRevente(), aTargetEO.getDateRevente(), aTargetEO::setDateRevente, isChanged);
		isChanged = updateValue(aSource.getNumImmatVo(), aTargetEO.getNumImmatVo(), aTargetEO::setNumImmatVo, isChanged);
		isChanged = updateValue(aSource.getDateImmatVo(), aTargetEO.getDateImmatVo(), aTargetEO::setDateImmatVo, isChanged);
		isChanged = updateValue(aSource.getDateAnnulRevente(), aTargetEO.getDateAnnulRevente(), aTargetEO::setDateAnnulRevente, isChanged);
		isChanged = updateValue(aSource.getStatutCaf(), aTargetEO.getStatutCaf(), aTargetEO::setStatutCaf, isChanged);
		isChanged = updateValue(aSource.getStatutVin(), aTargetEO.getStatutVin(), aTargetEO::setStatutVin, isChanged);
		isChanged = updateValue(aSource.getInddemo(), aTargetEO.getInddemo(), aTargetEO::setInddemo, isChanged);
		isChanged = updateValue(aSource.getTopvead(), aTargetEO.getTopvead(), aTargetEO::setTopvead, isChanged);
		isChanged = updateValue(aSource.getVeSaleRegDate(), aTargetEO.getVeSaleRegDate(), aTargetEO::setVeSaleRegDate, isChanged);
		isChanged = updateValue(aSource.getVeSaleRegNumber(), aTargetEO.getVeSaleRegNumber(), aTargetEO::setVeSaleRegNumber, isChanged);
		isChanged = updateValue(aSource.getWtyStartDtAuto(), aTargetEO.getWtyStartDtAuto(), aTargetEO::setWtyStartDtAuto, isChanged);

		isChanged = updateValue(resolveIsDeletedFlag(aSource), aTargetEO.isDeleted(), aTargetEO::setDeleted, isChanged);

		if (isChanged) {
			aTargetEO.setDateExtraction(aSource.getDateExtraction());
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	public BCnExternalCronosDataType getDataType() {
		return BCnExternalCronosDataType.VE1X;
	}

	@Override
	protected Class<? extends BCcCronosVe1x> getExportDataClass() {
		return BCcCronosVe1x.class;
	}
}
