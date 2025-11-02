package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCcCronosCf2x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCronosCf2x;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosCf2xEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosCf2xProvider}
 * </p>
 * <p>
 * Description: Cronos AF1X provider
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
public class BCcExternalCronosCf2xProvider extends BCcExternalCronosCommonImportProvider<BCiCronosCf2x> {

	private static final Map<String, Function<BCiCronosCf2x, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiCronosCf2x, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiCronosCf2x::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiCronosCf2x::getMandantCode);
		map.put(
				BCcgEntityMetadata.CRONOS_CF2X_EO.CCF,
				BCiCronosCf2x::getCcf);
		map.put(
				BCcgEntityMetadata.CRONOS_CF2X_EO.TYPE,
				BCiCronosCf2x::getType);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiCronosCf2x, Object>> getMandatoryFieldMap(BCiCronosCf2x aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiCronosCf2x aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCronosCf2xEO cronosCf2xEO = cronosDAO.findCronosCf2x(aMarketMandantId, aImportData.getCcf(), aImportData.getType());
		if (cronosCf2xEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			cronosCf2xEO = new BCcCronosCf2xEO();
			cronosCf2xEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, cronosCf2xEO, aExternalSystemLogEO);

			validateAndInsert(cronosCf2xEO, aDataIdent, cronosDAO::insertCronosCf2x, aImportResultContext, aImportResult);
		}
		else if (validateExportDate(cronosCf2xEO.getDateExtraction(), aImportData, aDataIdent, aImportResultContext, aImportResult)) {
			fillData(aImportData, cronosCf2xEO, aExternalSystemLogEO);
			validateUpdate(cronosCf2xEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiCronosCf2x aSource, BCcCronosCf2xEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getTopAppli(), aTargetEO.getTopAppli(), aTargetEO::setTopAppli, false);
		isChanged = updateValue(aSource.getCcf(), aTargetEO.getCcf(), aTargetEO::setCcf, isChanged);
		isChanged = updateValue(aSource.getType(), aTargetEO.getType(), aTargetEO::setType, isChanged);
		isChanged = updateValue(aSource.getCivil(), aTargetEO.getCivil(), aTargetEO::setCivil, isChanged);
		isChanged = updateValue(aSource.getNom(), aTargetEO.getNom(), aTargetEO::setNom, isChanged);
		isChanged = updateValue(aSource.getPrenom(), aTargetEO.getPrenom(), aTargetEO::setPrenom, isChanged);
		isChanged = updateValue(aSource.getEntreprise(), aTargetEO.getEntreprise(), aTargetEO::setEntreprise, isChanged);
		isChanged = updateValue(aSource.getSocieteMere(), aTargetEO.getSocieteMere(), aTargetEO::setSocieteMere, isChanged);
		isChanged = updateValue(aSource.getSecteur(), aTargetEO.getSecteur(), aTargetEO::setSecteur, isChanged);
		isChanged = updateValue(aSource.getTva(), aTargetEO.getTva(), aTargetEO::setTva, isChanged);
		isChanged = updateValue(aSource.getAd(), aTargetEO.getAd(), aTargetEO::setAd, isChanged);
		isChanged = updateValue(aSource.getComplementAd(), aTargetEO.getComplementAd(), aTargetEO::setComplementAd, isChanged);
		isChanged = updateValue(aSource.getProvinceAd(), aTargetEO.getProvinceAd(), aTargetEO::setProvinceAd, isChanged);
		isChanged = updateValue(aSource.getCpAd(), aTargetEO.getCpAd(), aTargetEO::setCpAd, isChanged);
		isChanged = updateValue(aSource.getVilleAd(), aTargetEO.getVilleAd(), aTargetEO::setVilleAd, isChanged);
		isChanged = updateValue(aSource.getPaysAd(), aTargetEO.getPaysAd(), aTargetEO::setPaysAd, isChanged);
		isChanged = updateValue(aSource.getProfession(), aTargetEO.getProfession(), aTargetEO::setProfession, isChanged);
		isChanged = updateValue(aSource.getLangue(), aTargetEO.getLangue(), aTargetEO::setLangue, isChanged);
		isChanged = updateValue(aSource.getDateNaissance(), aTargetEO.getDateNaissance(), aTargetEO::setDateNaissance, isChanged);
		isChanged = updateValue(aSource.getNumSecu(), aTargetEO.getNumSecu(), aTargetEO::setNumSecu, isChanged);
		isChanged = updateValue(aSource.getProgFidel(), aTargetEO.getProgFidel(), aTargetEO::setProgFidel, isChanged);
		isChanged = updateValue(aSource.getTelPortPerso(), aTargetEO.getTelPortPerso(), aTargetEO::setTelPortPerso, isChanged);
		isChanged = updateValue(aSource.getTelFixePro(), aTargetEO.getTelFixePro(), aTargetEO::setTelFixePro, isChanged);
		isChanged = updateValue(aSource.getTelFixePerso(), aTargetEO.getTelFixePerso(), aTargetEO::setTelFixePerso, isChanged);
		isChanged = updateValue(aSource.getMailPerso(), aTargetEO.getMailPerso(), aTargetEO::setMailPerso, isChanged);
		isChanged = updateValue(aSource.getMailPro(), aTargetEO.getMailPro(), aTargetEO::setMailPro, isChanged);
		isChanged = updateValue(aSource.getTypeCcf(), aTargetEO.getTypeCcf(), aTargetEO::setTypeCcf, isChanged);

		isChanged = updateValue(resolveIsDeletedFlag(aSource), aTargetEO.isDeleted(), aTargetEO::setDeleted, isChanged);

		if (isChanged) {
			aTargetEO.setDateExtraction(aSource.getDateExtraction());
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	public BCnExternalCronosDataType getDataType() {
		return BCnExternalCronosDataType.CF2X;
	}

	@Override
	protected Class<? extends BCcCronosCf2x> getExportDataClass() {
		return BCcCronosCf2x.class;
	}
}
