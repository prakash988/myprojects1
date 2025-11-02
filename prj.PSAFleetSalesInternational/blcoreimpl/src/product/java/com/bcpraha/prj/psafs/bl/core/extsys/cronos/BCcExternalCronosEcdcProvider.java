package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCcCronosEcdc;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCiCronosEcdc;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.data.BCnExternalCronosDataType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosEcdcEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCronosEcdcProvider}
 * </p>
 * <p>
 * Description: ECDC provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.02.2021 10:13
 */
@Component
public class BCcExternalCronosEcdcProvider extends BCcExternalCronosCommonImportProvider<BCiCronosEcdc> {

	private static final Map<String, Function<BCiCronosEcdc, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiCronosEcdc, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiCronosEcdc::getMarketCode);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiCronosEcdc::getMandantCode);
		map.put(
				BCcgEntityMetadata.CRONOS_ECDC_EO.CO_NUMBER,
				BCiCronosEcdc::getCoNumber);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected Map<String, Function<BCiCronosEcdc, Object>> getMandatoryFieldMap(BCiCronosEcdc aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiCronosEcdc aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalCronosImportResultContext aImportResultContext,
			BCiExternalCronosImportResult aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCronosEcdcEO cronosEcdcEO = cronosDAO.findCronosEcdc(aMarketMandantId, aImportData.getCoNumber());
		if (cronosEcdcEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			cronosEcdcEO = new BCcCronosEcdcEO();
			cronosEcdcEO.setMarketMandant(marketMandantEO);
			fillData(aImportData, cronosEcdcEO, aExternalSystemLogEO);

			validateAndInsert(cronosEcdcEO, aDataIdent, cronosDAO::insertCronosEcdc, aImportResultContext, aImportResult);
		}
		else {
			fillData(aImportData, cronosEcdcEO, aExternalSystemLogEO);
			validateUpdate(cronosEcdcEO, aDataIdent, aImportResultContext, aImportResult);
		}

	}

	private boolean fillData(BCiCronosEcdc aSource, BCcCronosEcdcEO aTargetEO, BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getCoEnCode(), aTargetEO.getCoEnCode(), aTargetEO::setCoEnCode, false);
		isChanged = updateValue(aSource.getFeccNumlivia(), aTargetEO.getFeccNumlivia(), aTargetEO::setFeccNumlivia, isChanged);
		isChanged = updateValue(aSource.getCoNumber(), aTargetEO.getCoNumber(), aTargetEO::setCoNumber, isChanged);
		isChanged = updateValue(aSource.getFeccNumsvp(), aTargetEO.getFeccNumsvp(), aTargetEO::setFeccNumsvp, isChanged);
		isChanged = updateValue(aSource.getCnLastName(), aTargetEO.getCnLastName(), aTargetEO::setCnLastName, isChanged);
		isChanged = updateValue(aSource.getVtFamilyCode(), aTargetEO.getVtFamilyCode(), aTargetEO::setVtFamilyCode, isChanged);
		isChanged = updateValue(aSource.getVtBodyCode(), aTargetEO.getVtBodyCode(), aTargetEO::setVtBodyCode, isChanged);
		isChanged = updateValue(aSource.getVtBadgeCode(), aTargetEO.getVtBadgeCode(), aTargetEO::setVtBadgeCode, isChanged);
		isChanged = updateValue(aSource.getVtEngineCode(), aTargetEO.getVtEngineCode(), aTargetEO::setVtEngineCode, isChanged);
		isChanged = updateValue(aSource.getVtGearboxCode(), aTargetEO.getVtGearboxCode(), aTargetEO::setVtGearboxCode, isChanged);
		isChanged = updateValue(aSource.getVtBaseCode(), aTargetEO.getVtBaseCode(), aTargetEO::setVtBaseCode, isChanged);
		isChanged = updateValue(aSource.getVtCustomerCode(), aTargetEO.getVtCustomerCode(), aTargetEO::setVtCustomerCode, isChanged);
		isChanged = updateValue(aSource.getVtYearCode(), aTargetEO.getVtYearCode(), aTargetEO::setVtYearCode, isChanged);
		isChanged = updateValue(aSource.getVtPaintCode(), aTargetEO.getVtPaintCode(), aTargetEO::setVtPaintCode, isChanged);
		isChanged = updateValue(aSource.getVtTrimCode(), aTargetEO.getVtTrimCode(), aTargetEO::setVtTrimCode, isChanged);
		isChanged = updateValue(aSource.getCoCreationDate(), aTargetEO.getCoCreationDate(), aTargetEO::setCoCreationDate, isChanged);
		isChanged = updateValue(aSource.getCoTradeIn(), aTargetEO.getCoTradeIn(), aTargetEO::setCoTradeIn, isChanged);
		isChanged = updateValue(aSource.getCodeVendeur(), aTargetEO.getCodeVendeur(), aTargetEO::setCodeVendeur, isChanged);
		isChanged = updateValue(aSource.getCoBroker(), aTargetEO.getCoBroker(), aTargetEO::setCoBroker, isChanged);
		isChanged = updateValue(aSource.getCoOrigin(), aTargetEO.getCoOrigin(), aTargetEO::setCoOrigin, isChanged);
		isChanged = updateValue(aSource.getTyputil(), aTargetEO.getTyputil(), aTargetEO::setTyputil, isChanged);
		isChanged = updateValue(aSource.getVtEquipmentsFlat4(), aTargetEO.getVtEquipmentsFlat4(), aTargetEO::setVtEquipmentsFlat4, isChanged);
		isChanged = updateValue(aSource.getVtCommercial(), aTargetEO.getVtCommercial(), aTargetEO::setVtCommercial, isChanged);
		isChanged = updateValue(aSource.getFeccLibmoteur(), aTargetEO.getFeccLibmoteur(), aTargetEO::setFeccLibmoteur, isChanged);
		isChanged = updateValue(aSource.getFeccCodop1(), aTargetEO.getFeccCodop1(), aTargetEO::setFeccCodop1, isChanged);
		isChanged = updateValue(aSource.getFeccCodop2(), aTargetEO.getFeccCodop2(), aTargetEO::setFeccCodop2, isChanged);
		isChanged = updateValue(aSource.getFeccCodop3(), aTargetEO.getFeccCodop3(), aTargetEO::setFeccCodop3, isChanged);
		isChanged = updateValue(aSource.getFeccCodop4(), aTargetEO.getFeccCodop4(), aTargetEO::setFeccCodop4, isChanged);
		isChanged = updateValue(aSource.getFeccCodop5(), aTargetEO.getFeccCodop5(), aTargetEO::setFeccCodop5, isChanged);
		isChanged = updateValue(aSource.getFeccOrigop1(), aTargetEO.getFeccOrigop1(), aTargetEO::setFeccOrigop1, isChanged);
		isChanged = updateValue(aSource.getFeccOrigop2(), aTargetEO.getFeccOrigop2(), aTargetEO::setFeccOrigop2, isChanged);
		isChanged = updateValue(aSource.getFeccOrigop3(), aTargetEO.getFeccOrigop3(), aTargetEO::setFeccOrigop3, isChanged);
		isChanged = updateValue(aSource.getFeccOrigop4(), aTargetEO.getFeccOrigop4(), aTargetEO::setFeccOrigop4, isChanged);
		isChanged = updateValue(aSource.getFeccOrigop5(), aTargetEO.getFeccOrigop5(), aTargetEO::setFeccOrigop5, isChanged);
		isChanged = updateValue(aSource.getRemisePourcen(), aTargetEO.getRemisePourcen(), aTargetEO::setRemisePourcen, isChanged);
		isChanged = updateValue(aSource.getCoDiscount(), aTargetEO.getCoDiscount(), aTargetEO::setCoDiscount, isChanged);
		isChanged = updateValue(aSource.getCoPromotionCode1(), aTargetEO.getCoPromotionCode1(), aTargetEO::setCoPromotionCode1, isChanged);
		isChanged = updateValue(aSource.getCoPromotionCode2(), aTargetEO.getCoPromotionCode2(), aTargetEO::setCoPromotionCode2, isChanged);
		isChanged = updateValue(aSource.getCoDisChannel(), aTargetEO.getCoDisChannel(), aTargetEO::setCoDisChannel, isChanged);
		isChanged = updateValue(aSource.getDisLibelle(), aTargetEO.getDisLibelle(), aTargetEO::setDisLibelle, isChanged);
		isChanged = updateValue(aSource.getCoSubDisChannel(), aTargetEO.getCoSubDisChannel(), aTargetEO::setCoSubDisChannel, isChanged);
		isChanged = updateValue(aSource.getSubdisLibelle(), aTargetEO.getSubdisLibelle(), aTargetEO::setSubdisLibelle, isChanged);
		isChanged = updateValue(aSource.getCoSsubDisChan(), aTargetEO.getCoSsubDisChan(), aTargetEO::setCoSsubDisChan, isChanged);
		isChanged = updateValue(aSource.getSsubdisLibelle(), aTargetEO.getSsubdisLibelle(), aTargetEO::setSsubdisLibelle, isChanged);
		isChanged = updateValue(aSource.getVtEquipments4(), aTargetEO.getVtEquipments4(), aTargetEO::setVtEquipments4, isChanged);
		isChanged = updateValue(aSource.getFeccNumprot(), aTargetEO.getFeccNumprot(), aTargetEO::setFeccNumprot, isChanged);
		isChanged = updateValue(aSource.getFeccNumligprot(), aTargetEO.getFeccNumligprot(), aTargetEO::setFeccNumligprot, isChanged);
		isChanged = updateValue(aSource.getCoAcquisitionType(), aTargetEO.getCoAcquisitionType(), aTargetEO::setCoAcquisitionType, isChanged);

		if (isChanged) {
			aTargetEO.setLastExternalSystemLog(aExternalSystemLogEO);
		}
		return isChanged;
	}

	@Override
	protected Class<? extends BCiCronosEcdc> getExportDataClass() {
		return BCcCronosEcdc.class;
	}

	@Override
	public BCnExternalCronosDataType getDataType() {
		return BCnExternalCronosDataType.ECDC;
	}
}
