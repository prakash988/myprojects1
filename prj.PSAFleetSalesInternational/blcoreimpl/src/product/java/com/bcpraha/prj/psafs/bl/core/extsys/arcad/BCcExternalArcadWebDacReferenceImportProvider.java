package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvRegexReader;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCcWebDacReference;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.data.BCiWebDacReference;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalSimpleDataImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.arcad.BCiArcadDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadWebDacReferenceEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;

/**
 * <p>
 * Title: {@link BCcExternalArcadWebDacReferenceImportProvider}
 * </p>
 * <p>
 * Description: BCcExternalArcadWebDacReferenceImportProvider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 03.02.2023 11:15
 */
@Service
public class BCcExternalArcadWebDacReferenceImportProvider extends
		BCcExternalSimpleDataImportProvider<BCiWebDacReference, BCiExternalImportResultContext, BCiExternalImportResult<BCiExternalImportResultContext>>
		implements BCiExternalArcadWebDacReferenceImportProvider {

	private static final Map<String, Function<BCiWebDacReference, Object>> MANDATORY_FIELD_MAP;

	static {
		Map<String, Function<BCiWebDacReference, Object>> map = new LinkedHashMap<>();
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MARKET,
				BCiWebDacReference::getCodePays);
		map.put(
				BCcgEntityMetadata.MARKET_MANDANT_EO.MANDANT,
				BCiWebDacReference::getCodeMarque);
		map.put(
				BCcgEntityMetadata.ARCAD_WEB_DAC_REFERENCE_EO.RRDI_NUMBER,
				BCiWebDacReference::getActor);

		MANDATORY_FIELD_MAP = Collections.unmodifiableMap(map);
	}

	@Override
	protected void importData(
			BCcDataId aMarketMandantId,
			BCiWebDacReference aImportData,
			List<String> aDataIdent,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalImportResultContext aImportResultContext,
			BCiExternalImportResult<BCiExternalImportResultContext> aImportResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcArcadWebDacReferenceEO arcadWebDacReferenceEO = arcadDAO.findArcadWebDacReference(
				aMarketMandantId,
				aImportData.getActor());
		if (arcadWebDacReferenceEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

			arcadWebDacReferenceEO = new BCcArcadWebDacReferenceEO();
			arcadWebDacReferenceEO.setMarketMandant(marketMandantEO);
			arcadWebDacReferenceEO.setRrdiNumber(aImportData.getActor());

			fillArcadZone(aImportData, arcadWebDacReferenceEO, aExternalSystemLogEO);
			validateAndInsert(arcadWebDacReferenceEO, aDataIdent, arcadDAO::insertArcadWebDacReference, aImportResultContext, aImportResult);
		}
		else {

			boolean dataRelevant = isDataRelevant(aImportData, arcadWebDacReferenceEO.getLastExternalSystemLog());
			if (!dataRelevant) {
				return;
			}

			boolean isChanged = fillArcadZone(aImportData, arcadWebDacReferenceEO, aExternalSystemLogEO);
			if (isChanged) {
				validateUpdate(arcadWebDacReferenceEO, aDataIdent, aImportResultContext, aImportResult);
			}
		}
	}

	private boolean fillArcadZone(
			BCiWebDacReference aSource,
			BCcArcadWebDacReferenceEO aTarget,
			BCcExternalSystemLogEO aExternalSystemLogEO) {

		boolean isChanged = updateValue(aSource.getDealer(), aTarget.getWebDacNumber(), aTarget::setWebDacNumber, false);
		isChanged = updateValue(aSource.getOic(), aTarget.getOic(), aTarget::setOic, isChanged);
		isChanged = updateValue(aSource.getDateCreat(), aTarget.getCreatedAt(), aTarget::setCreatedAt, isChanged);
		isChanged = updateValue(aSource.getDateModif(), aTarget.getChangedAt(), aTarget::setChangedAt, isChanged);

		if (aTarget.getChangedAt() == null) {
			isChanged = updateValue(aSource.getDateModif(), aTarget.getCreatedAt(), aTarget::setChangedAt, isChanged);
		}

		if (isChanged) {
			aTarget.setLastExternalSystemLog(aExternalSystemLogEO);
		}

		return isChanged;
	}

	@Override
	protected Map<String, Function<BCiWebDacReference, Object>> getMandatoryFieldMap(BCiWebDacReference aImportData) {
		return MANDATORY_FIELD_MAP;
	}

	@Override
	public BCiCsvParser<BCiWebDacReference, ?> createCsvParser() {

		BCiCsvParser<BCiWebDacReference, ?> parser = createDefaultCsvParser(
				new BCcCsvAnnotationTranslateMappingStrategy<>(BCcWebDacReference.class),
				BCcExternalArcadConfiguration.getEncoding(),
				BCcCsvRegexReader.class,
				BCsLocaleContextHolder.getLocale());

		parser.setDelimiter(';');

		return parser;
	}

	protected boolean isDataRelevant(BCiWebDacReference aImportData, BCcExternalSystemLogEO aLastExternalSystemLogEO) {
		if (aLastExternalSystemLogEO == null || aImportData.getDateModif() == null) {
			return true;
		}
		return aLastExternalSystemLogEO.getStartedAt().before(aImportData.getDateModif());
	}

	@Override
	protected String resolveDataContextCode() {
		return null;
	}
}
