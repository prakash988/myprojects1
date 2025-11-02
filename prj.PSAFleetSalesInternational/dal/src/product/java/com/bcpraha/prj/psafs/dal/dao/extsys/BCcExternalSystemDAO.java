package com.bcpraha.prj.psafs.dal.dao.extsys;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCcBeanTransformer;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationState;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.admin.system.BCiExternalSystemConfigurationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCcgdExternalSystemLogSubItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemLogItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemLogSubItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCigdExternalSystemLogItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgExternalBonusCarModelLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgExternalBonusExcludedCustomerLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgExternalBonusLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgExternalBonusPaymentLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcgExternalBonusProtocolLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgExternalCarModelLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgExternalCustomerLeaserLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgExternalCustomerLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgExternalCustomerPersonLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgExternalDealerLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgExternalDealerPersonLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemDataConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogItemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcgExternalSystemConfigurationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcgExternalSystemEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcgExternalSystemLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcgExternalSystemLogItemEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcgArcadActorEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcgArcadActorZoneEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcgArcadRegionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcgArcadWebDacReferenceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcgArcadZoneEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosAf1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosCf1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosCf2xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosCf5xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosCr1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosDp1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosDt1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosEcdcEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosEn1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosLa1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosLo1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosTi1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosVe1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcCommercialModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcCommercialVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcExternalColorTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcOptLinkedExteriorColorEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcOptionalCategoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcTechnicalDataEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcVehicleEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcVehicleExteriorColorCodeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcVehicleOptEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcVehicleOptPriceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcVehicleTechnicalSheetCodeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcVehicleTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.isis.BCcgIsisCoftEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.isis.BCcgIsisEfftEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgExternalFinancialApprovalDocumentLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgExternalFinancialApprovalLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolAccountingDefinitionLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolCarModelLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolDealerAccessLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolLeaserLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolPromoCodeLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgExternalProtocolRequestLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgExternalRegionLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgExternalSalesAreaLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMandantEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketMandantEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.Coalesce;
import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.SimpleExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcExternalSystemDAO}
 * </p>
 * <p>
 * Description: External system DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/28/2020 10:28 AM
 */
@Repository
public class BCcExternalSystemDAO extends BCcCommonDAO implements BCiExternalSystemDAO {

	private static final List<BCcExternalSystemLogReferenceHolder<?>> EXTERNAL_SYSTEM_LOG_REFERENCE_HOLDER_LIST = List.of(
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalBonusCarModelLogEOMetadata.externalBonusCarModelLog,
					e -> e.externalBonusCarModelLogId,
					e -> e.externalSystemLog,
					e -> e.externalBonusCarModel.lastExternalExportLog.externalBonusCarModelLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalBonusExcludedCustomerLogEOMetadata.externalBonusExcludedCustomerLog,
					e -> e.externalBonusExcludedCustomerLogId,
					e -> e.externalSystemLog,
					e -> e.externalBonusExcludedCustomer.lastExternalExportLog.externalBonusExcludedCustomerLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalBonusLogEOMetadata.externalBonusLog,
					e -> e.externalBonusLogId,
					e -> e.externalSystemLog,
					e -> e.externalBonus.lastExternalExportLog.externalBonusLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalBonusPaymentLogEOMetadata.externalBonusPaymentLog,
					e -> e.externalBonusPaymentLogId,
					e -> e.externalSystemLog,
					e -> e.externalBonusPayment.lastExternalExportLog.externalBonusPaymentLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalBonusProtocolLogEOMetadata.externalBonusProtocolLog,
					e -> e.externalBonusProtocolLogId,
					e -> e.externalSystemLog,
					e -> e.externalBonusProtocol.lastExternalExportLog.externalBonusProtocolLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalCarModelLogEOMetadata.externalCarModelLog,
					e -> e.externalCarModelLogId,
					e -> e.externalSystemLog,
					e -> e.externalCarModel.lastExternalExportLog.externalCarModelLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalCustomerLeaserLogEOMetadata.externalCustomerLeaserLog,
					e -> e.externalCustomerLeaserLogId,
					e -> e.externalSystemLog,
					e -> e.externalCustomerLeaser.lastExternalExportLog.externalCustomerLeaserLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalCustomerLogEOMetadata.externalCustomerLog,
					e -> e.externalCustomerLogId,
					e -> e.externalSystemLog,
					e -> e.externalCustomer.lastExternalExportLog.externalCustomerLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalCustomerPersonLogEOMetadata.externalCustomerPersonLog,
					e -> e.externalCustomerPersonLogId,
					e -> e.externalSystemLog,
					e -> e.externalCustomerPerson.lastExternalExportLog.externalCustomerPersonLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalDealerLogEOMetadata.externalDealerLog,
					e -> e.externalDealerLogId,
					e -> e.externalSystemLog,
					e -> e.externalDealer.lastExternalImportLog.externalDealerLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalDealerPersonLogEOMetadata.externalDealerPersonLog,
					e -> e.externalDealerPersonLogId,
					e -> e.externalSystemLog,
					e -> e.externalDealerPerson.lastExternalImportLog.externalDealerPersonLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalFinancialApprovalDocumentLogEOMetadata.externalFinancialApprovalDocumentLog,
					e -> e.externalFinancialApprovalDocumentLogId,
					e -> e.externalSystemLog,
					e -> e.externalFinancialApprovalDocument.lastExternalExportLog.externalFinancialApprovalDocumentLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalFinancialApprovalLogEOMetadata.externalFinancialApprovalLog,
					e -> e.externalFinancialApprovalLogId,
					e -> e.externalSystemLog,
					e -> e.externalFinancialApproval.lastExternalExportLog.externalFinancialApprovalLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalProtocolAccountingDefinitionLogEOMetadata.externalProtocolAccountingDefinitionLog,
					e -> e.externalProtocolAccountingDefinitionLogId,
					e -> e.externalSystemLog,
					e -> e.externalProtocolAccountingDefinition.lastExternalExportLog.externalProtocolAccountingDefinitionLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalProtocolCarModelLogEOMetadata.externalProtocolCarModelLog,
					e -> e.externalProtocolCarModelLogId,
					e -> e.externalSystemLog,
					e -> e.externalProtocolCarModel.lastExternalExportLog.externalProtocolCarModelLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalProtocolDealerAccessLogEOMetadata.externalProtocolDealerAccessLog,
					e -> e.externalProtocolDealerAccessLogId,
					e -> e.externalSystemLog,
					e -> e.externalProtocolDealerAccess.lastExternalExportLog.externalProtocolDealerAccessLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalProtocolLeaserLogEOMetadata.externalProtocolLeaserLog,
					e -> e.externalProtocolLeaserLogId,
					e -> e.externalSystemLog,
					e -> e.externalProtocolLeaser.lastExternalExportLog.externalProtocolLeaserLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalProtocolLogEOMetadata.externalProtocolLog,
					e -> e.externalProtocolLogId,
					e -> e.externalSystemLog,
					e -> e.externalProtocol.lastExternalExportLog.externalProtocolLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalProtocolPromoCodeLogEOMetadata.externalProtocolPromoCodeLog,
					e -> e.externalProtocolPromoCodeLogId,
					e -> e.externalSystemLog,
					e -> e.externalProtocolPromoCode.lastExternalExportLog.externalProtocolPromoCodeLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalProtocolRequestLogEOMetadata.externalProtocolRequestLog,
					e -> e.externalProtocolRequestLogId,
					e -> e.externalSystemLog,
					e -> e.externalProtocolRequest.lastExternalExportLog.externalProtocolRequestLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalRegionLogEOMetadata.externalRegionLog,
					e -> e.externalRegionLogId,
					e -> e.externalSystemLog,
					e -> e.externalRegion.lastExternalImportLog.externalRegionLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalSalesAreaLogEOMetadata.externalSalesAreaLog,
					e -> e.externalSalesAreaLogId,
					e -> e.externalSystemLog,
					e -> e.externalSalesArea.lastExternalImportLog.externalSalesAreaLogId),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgArcadActorEOMetadata.arcadActor,
					e -> e.arcadActorId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgArcadActorZoneEOMetadata.arcadActorZone,
					e -> e.arcadActorZoneId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgArcadRegionEOMetadata.arcadRegion,
					e -> e.arcadRegionId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgArcadWebDacReferenceEOMetadata.arcadWebDacReference,
					e -> e.arcadWebDacReferenceId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgArcadZoneEOMetadata.arcadZone,
					e -> e.arcadZoneId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgCronosAf1xEOMetadata.cronosAf1x,
					e -> e.cronosAf1xId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgCronosCf1xEOMetadata.cronosCf1x,
					e -> e.cronosCf1xId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgCronosCf2xEOMetadata.cronosCf2x,
					e -> e.cronosCf2xId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgCronosCf5xEOMetadata.cronosCf5x,
					e -> e.cronosCf5xId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgCronosCr1xEOMetadata.cronosCr1x,
					e -> e.cronosCr1xId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgCronosDp1xEOMetadata.cronosDp1x,
					e -> e.cronosDp1xId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgCronosDt1xEOMetadata.cronosDt1x,
					e -> e.cronosDt1xId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgCronosEcdcEOMetadata.cronosEcdc,
					e -> e.cronosEcdcId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgCronosEn1xEOMetadata.cronosEn1x,
					e -> e.cronosEn1xId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgCronosLa1xEOMetadata.cronosLa1x,
					e -> e.cronosLa1xId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgCronosLo1xEOMetadata.cronosLo1x,
					e -> e.cronosLo1xId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgCronosTi1xEOMetadata.cronosTi1x,
					e -> e.cronosTi1xId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgCronosVe1xEOMetadata.cronosVe1x,
					e -> e.cronosVe1xId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgFpcCommercialModelEOMetadata.fpcCommercialModel,
					e -> e.fpcCommercialModelId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgFpcCommercialVersionEOMetadata.fpcCommercialVersion,
					e -> e.fpcCommercialModelVersionId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgFpcExternalColorTypeEOMetadata.fpcExternalColorType,
					e -> e.fpcExternalColorTypeId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgFpcOptionalCategoryEOMetadata.fpcOptionalCategory,
					e -> e.fpcOptionalCategoryId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgFpcOptLinkedExteriorColorEOMetadata.fpcOptLinkedExteriorColor,
					e -> e.fpcOptLinkedExteriorColorId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgFpcTechnicalDataEOMetadata.fpcTechnicalData,
					e -> e.fpcTechnicalDataId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgFpcVehicleEOMetadata.fpcVehicle,
					e -> e.fpcVehicleId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgFpcVehicleExteriorColorCodeEOMetadata.fpcVehicleExteriorColorCode,
					e -> e.fpcVehicleExteriorColorCodeId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgFpcVehicleOptEOMetadata.fpcVehicleOpt,
					e -> e.fpcVehicleOptId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgFpcVehicleOptPriceEOMetadata.fpcVehicleOptPrice,
					e -> e.fpcVehicleOptPriceId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgFpcVehicleTechnicalSheetCodeEOMetadata.fpcVehicleTechnicalSheetCode,
					e -> e.fpcVehicleTechnicalSheetCodeId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgFpcVehicleTypeEOMetadata.fpcVehicleType,
					e -> e.fpcVehicleTypeId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgIsisCoftEOMetadata.isisCoft,
					e -> e.isisCoftId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgIsisEfftEOMetadata.isisEfft,
					e -> e.isisEfftId,
					e -> e.lastExternalSystemLog,
					e -> null),
			new BCcExternalSystemLogReferenceHolder<>(
					BCcgExternalCarModelVersionEOMetadata.externalCarModelVersion,
					e -> e.externalCarModelVersionId,
					e -> e.lastExternalSystemLog,
					e -> null));

	@Override
	public BCcExternalSystemEO getExternalSystem(BCcDataId aExternalSystemId) {
		BCcExternalSystemEO externalSystemEO = resolveData(BCcExternalSystemEO.class, aExternalSystemId, LockMode.NONE);
		return externalSystemEO;
	}

	@Override
	public BCcExternalSystemEO getExternalSystem(String aExternalSystemCode) {

		BCcgExternalSystemEOMetadata metadata = BCcgExternalSystemEOMetadata.externalSystem;
		HibernateQuery<BCcExternalSystemEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalSystemCode.eq(aExternalSystemCode));

		BCcExternalSystemEO externalSystemEO = findUniqueByQuery(query, true);
		return externalSystemEO;
	}

	@Override
	public BCcExternalSystemConfigurationEO findExternalSystemConfiguration(BCcDataId aExternalSystemId, BCcDataId aMarketMandantId) {

		BCcgExternalSystemConfigurationEOMetadata metadata = BCcgExternalSystemConfigurationEOMetadata.externalSystemConfiguration;
		HibernateQuery<BCcExternalSystemConfigurationEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalSystem.externalSystemId.eq(aExternalSystemId));
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));

		BCcExternalSystemConfigurationEO externalSystemConfigurationEO = findUniqueByQuery(query, false);

		return externalSystemConfigurationEO;
	}

	@Override
	public BCcExternalSystemConfigurationEO getExternalSystemConfiguration(BCcDataId aExternalSystemConfigurationId) {
		BCcExternalSystemConfigurationEO externalSystemConfigurationEO = resolveData(
				BCcExternalSystemConfigurationEO.class,
				aExternalSystemConfigurationId,
				LockMode.NONE);
		return externalSystemConfigurationEO;
	}

	@Override
	public List<BCcExternalSystemConfigurationEO> getExternalSystemConfigurationList(
			BCcDataId aExternalSystemId,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			Boolean aIsExportSupported,
			Boolean aIsImportSupported) {

		BCcgExternalSystemConfigurationEOMetadata metadata = BCcgExternalSystemConfigurationEOMetadata.externalSystemConfiguration;
		HibernateQuery<BCcExternalSystemConfigurationEO> query = createDetachedQueryFrom(metadata);

		if (aExternalSystemId != null) {
			query.where(metadata.externalSystem.externalSystemId.eq(aExternalSystemId));
		}
		if (aMarketId != null) {
			query.where(metadata.marketMandant.market.marketId.eq(aMarketId));
		}
		if (aMandantId != null) {
			query.where(metadata.marketMandant.mandant.mandantId.eq(aMandantId));
		}
		if (aIsExportSupported != null) {
			query.where(metadata.isExportSupported.eq(aIsExportSupported));
		}
		if (aIsImportSupported != null) {
			query.where(metadata.isImportSupported.eq(aIsImportSupported));
		}

		List<BCcExternalSystemConfigurationEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCiExternalSystemConfigurationItemOTO> getExternalSystemConfigurationItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId, BCiDataFilterITO<?> aDataFilter) {
		BCcExternalSystemConfigurationForGridQueryBuilder queryBuilder = createExternalSystemConfigurationForGridQueryBuilder(
				aMarketMandantCondition, aMarketId);
		HibernateQuery<BCiExternalSystemConfigurationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiExternalSystemConfigurationItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getExternalSystemConfigurationItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId, BCiDataFilterITO<?> aDataFilter) {
		BCcExternalSystemConfigurationForGridQueryBuilder queryBuilder = createExternalSystemConfigurationForGridQueryBuilder(
				aMarketMandantCondition, aMarketId);
		HibernateQuery<BCiExternalSystemConfigurationItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcExternalSystemConfigurationForGridQueryBuilder createExternalSystemConfigurationForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition, BCcDataId aMarketId) {
		return new BCcExternalSystemConfigurationForGridQueryBuilder(aMarketMandantCondition, aMarketId);
	}

	@Override
	public BCcExternalSystemDataConfigurationEO insertExternalSystemDataConfiguration(BCcExternalSystemDataConfigurationEO aExternalSystemDataConfigurationEO) {
		BCcExternalSystemDataConfigurationEO externalSystemDataConfigurationEO = insertData(aExternalSystemDataConfigurationEO);
		externalSystemDataConfigurationEO.getExternalSystemConfiguration().getExternalSystemDataConfigurationCollection().add(
				externalSystemDataConfigurationEO);
		return externalSystemDataConfigurationEO;
	}

	@Override
	public List<BCiExternalSystemLogItemOTO> getExternalSystemLogItemList(
			BCiDataFilterITO<?> aDataFilter, BCiMarketMandantCondition aMarketMandantCondition) {

		BCcExternalSystemLogForGridQueryBuilder queryBuilder = createExternalSystemLogForGridQueryBuilder(aMarketMandantCondition);
		HibernateQuery<BCiExternalSystemLogItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiExternalSystemLogItemOTO> list = findAll(query, aDataFilter);

		resolveExternalSystemLogItemList(list, aMarketMandantCondition);

		return list;
	}

	private void resolveExternalSystemLogItemList(
			List<BCiExternalSystemLogItemOTO> aExternalSystemLogItemList,
			BCiMarketMandantCondition aMarketMandantCondition) {

		String delimiter = ";";

		for (BCiExternalSystemLogItemOTO externalSystemLogItemOTO : aExternalSystemLogItemList) {

			BCcDataId externalSystemLogId = externalSystemLogItemOTO.getExternalSystemLogId();
			List<BCiExternalSystemLogSubItemOTO> subItemList = getExternalSystemLogSubItemList(externalSystemLogId, aMarketMandantCondition);

			Set<String> marketNameSet = new HashSet<>();
			Set<BCnMandant> mandantSet = new HashSet<>();

			BCcExternalSystemLogEO externalSystemLogEO = getExternalSystemLog(externalSystemLogItemOTO.getExternalSystemLogId(), LockMode.NONE);

			if (externalSystemLogEO.getMarket() != null) {
				marketNameSet.add(externalSystemLogEO.getMarket().getMarketName());
			}

			if (externalSystemLogEO.getMandant() != null) {
				mandantSet.add(externalSystemLogEO.getMandant().getMandant());
			}

			for (BCcExternalSystemLogItemEO externalSystemLogItemEO : externalSystemLogEO.getExternalSystemLogItemCollection()) {
				if (externalSystemLogItemEO.getMarket() != null) {
					marketNameSet.add(externalSystemLogItemEO.getMarket().getMarketName());
				}
				if (externalSystemLogItemEO.getMarketMandant() != null) {
					marketNameSet.add(externalSystemLogItemEO.getMarketMandant().getMarket().getMarketName());
					mandantSet.add(externalSystemLogItemEO.getMarketMandant().getMandant().getMandant());
				}
			}

			String marketNames = marketNameSet.stream().sorted(String::compareTo).collect(Collectors.joining(delimiter));
			String mandants = mandantSet.stream()
					.sorted(Comparator.naturalOrder())
					.map(e -> BCsLocalizator.getText(e.getLocalizationKey()))
					.collect(Collectors.joining(delimiter));

			((BCigdExternalSystemLogItemOTO) externalSystemLogItemOTO).setSubItemList(subItemList);
			((BCigdExternalSystemLogItemOTO) externalSystemLogItemOTO).setMarketNames(marketNames);
			((BCigdExternalSystemLogItemOTO) externalSystemLogItemOTO).setMandants(mandants);
		}
	}

	private List<BCiExternalSystemLogSubItemOTO> getExternalSystemLogSubItemList(
			BCcDataId aExternalSystemLogId,
			BCiMarketMandantCondition aMarketMandantCondition) {

		BCcgExternalSystemLogItemEOMetadata metadata = BCcgExternalSystemLogItemEOMetadata.externalSystemLogItem;
		HibernateQuery<BCcExternalSystemLogItemEO> query = createDetachedQueryFrom(metadata);

		// allow fields with null values
		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		BCcgMandantEOMetadata mandantMetadata = BCcgMandantEOMetadata.bCcMandantEO1;
		BCcgMarketEOMetadata marketMetadata = BCcgMarketEOMetadata.market;
		BCcgMarketEOMetadata marketMetadata2 = new BCcgMarketEOMetadata("market2");

		query.leftJoin(metadata.market, marketMetadata);

		query.leftJoin(metadata.marketMandant, marketMandantMetadata);
		query.leftJoin(marketMandantMetadata.mandant, mandantMetadata);
		query.leftJoin(marketMandantMetadata.market, marketMetadata2);

		if (aMarketMandantCondition != null) {
			Predicate marketMandantPredicate = BCsCommonDaoUtils.createMarketMandantPredicate(
					aMarketMandantCondition,
					marketMetadata2.marketId,
					mandantMetadata.mandantId,
					marketMandantMetadata.marketMandantId);
			Predicate marketConditionPredicate = BCsCommonDaoUtils.createMarketConditionPredicate(
					aMarketMandantCondition,
					marketMetadata.marketId);

			BooleanBuilder booleanBuilder = new BooleanBuilder();
			booleanBuilder.and(marketMandantMetadata.isNull().or(marketMandantPredicate));
			booleanBuilder.and(marketMetadata.isNull().or(marketConditionPredicate));

			query.where(booleanBuilder.getValue());
		}

		Coalesce<String> marketNameCoalesce = new Coalesce<>(marketMetadata.marketName, marketMetadata2.marketName);

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(10);

		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_SUB_ITEM_OTO.EXTERNAL_SYSTEM_LOG_ITEM_ID, metadata.externalSystemLogItemId);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_SUB_ITEM_OTO.PROCESSED_RECORD_COUNT, metadata.processedRecordCount);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_SUB_ITEM_OTO.FAILED_RECORD_COUNT, metadata.failedRecordCount);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_SUB_ITEM_OTO.INSERTED_RECORD_COUNT, metadata.insertedRecordCount);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_SUB_ITEM_OTO.UPDATED_RECORD_COUNT, metadata.updatedRecordCount);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_SUB_ITEM_OTO.DELETED_RECORD_COUNT, metadata.deletedRecordCount);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_SUB_ITEM_OTO.MANDANT, mandantMetadata.mandant);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_SUB_ITEM_OTO.MARKET_NAME,
				marketNameCoalesce);
		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_SUB_ITEM_OTO.HAS_OPERATION_RESULT,
				metadata.operationResult.isNotEmpty());
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_EXTERNAL_SYSTEM_LOG_SUB_ITEM_OTO.CONTEXT_CODE, metadata.dataContextCode);

		query.where(metadata.externalSystemLog.externalSystemLogId.eq(aExternalSystemLogId));

		query.orderBy(metadata.dataContextCode.desc());
		query.orderBy(marketNameCoalesce.desc().nullsFirst());
		query.orderBy(mandantMetadata.mandantName.desc().nullsFirst());

		List<BCiExternalSystemLogSubItemOTO> list = findAll(query.select(new BCcBeanTransformer<>(
				BCcgdExternalSystemLogSubItemOTO.class,
				fieldProjectionMap)));
		return list;
	}

	@Override
	public Long getExternalSystemLogItemCount(
			BCiDataFilterITO<?> aDataFilter,
			BCiMarketMandantCondition aMarketMandantCondition) {

		BCcExternalSystemLogForGridQueryBuilder queryBuilder = createExternalSystemLogForGridQueryBuilder(aMarketMandantCondition);
		HibernateQuery<BCiExternalSystemLogItemOTO> query = queryBuilder.buildQuery(
				null,
				aDataFilter,
				false,
				false);

		Long count = getCount(query);
		return count;
	}

	private BCcExternalSystemLogForGridQueryBuilder createExternalSystemLogForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		return new BCcExternalSystemLogForGridQueryBuilder(aMarketMandantCondition);
	}

	@Override
	public BCcExternalSystemLogEO getExternalSystemLog(BCcDataId aExternalSystemLogId, LockMode aLockMode) {
		BCcExternalSystemLogEO extsysLogEO = resolveData(BCcExternalSystemLogEO.class, aExternalSystemLogId, aLockMode);
		return extsysLogEO;
	}

	@Override
	public BCcExternalSystemLogEO insertExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLogEO) {
		return insertData(aExternalSystemLogEO, true);
	}

	@Override
	public void deleteExternalSystemLog(BCcExternalSystemLogEO aExternalSystemLogEO) {

		List<EntityPathBase<?>> referentExternalLogList = new ArrayList<>();
		List<SimpleExpression<BCcDataId>> referredExternalSystemlLogIdList = new ArrayList<>();

		for (BCcExternalSystemLogReferenceHolder<?> externalSystemLogReferenceHolder : EXTERNAL_SYSTEM_LOG_REFERENCE_HOLDER_LIST) {

			if (externalSystemLogReferenceHolder.getParentExternalSystemLogReferenceIdMetadata() != null) {
				referentExternalLogList.add((EntityPathBase<?>) externalSystemLogReferenceHolder.getExternalSystemLogRelatedEntity());
				referredExternalSystemlLogIdList.add(externalSystemLogReferenceHolder.getExternalSystemLogReferenceMetadata().externalSystemLogId);
			}
		}

		BCsQueryDslDaoUtils.deleteReferents(
				referentExternalLogList,
				referredExternalSystemlLogIdList,
				aExternalSystemLogEO.getExternalSystemLogId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		deleteData(aExternalSystemLogEO);
	}

	@Override
	public BCcExternalSystemLogEO findLastExternalSystemLog(
			BCcDataId aExternalSystemId,
			BCnExternalSystemOperationType aOperationType,
			BCnExternalSystemDataExportType aDataExportType,
			BCnExternalSystemOperationState aExternalSystemOperationState) {

		BCcgExternalSystemLogEOMetadata metadata = BCcgExternalSystemLogEOMetadata.externalSystemLog;
		HibernateQuery<BCcExternalSystemLogEO> query = createDetachedQueryFrom(metadata);

		if (aExternalSystemId != null) {
			query.where(metadata.externalSystem.externalSystemId.eq(aExternalSystemId));
		}

		if (aOperationType != null) {
			query.where(metadata.operationType.eq(aOperationType));
		}

		if (aDataExportType != null) {
			query.where(metadata.dataExportType.eq(aDataExportType));
		}
		if (aExternalSystemOperationState != null) {
			query.where(metadata.operationState.eq(aExternalSystemOperationState));
		}

		query.orderBy(metadata.performedAt.desc());

		List<BCcExternalSystemLogEO> list = findAll(query, null, 1);

		if (list.isEmpty()) {
			return null;
		}
		else {
			BCcExternalSystemLogEO externalSystemLogEO = list.get(0);
			return externalSystemLogEO;
		}
	}

	@Override
	public List<BCcExternalSystemLogEO> getExternalSystemLogList(
			BCcDataId aExternalSystemId,
			String aExternalSystemCode,
			BCnExternalSystemOperationType aExternalSystemOperationType,
			Collection<BCnExternalSystemOperationState> aExternalSystemOperationStateCollection,
			Date aPerformedAtStartDate,
			Date aPerformedAtEndDate,
			Boolean aDocumentExist,
			Boolean aUnusedLogs,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCcgExternalSystemLogEOMetadata metadata = BCcgExternalSystemLogEOMetadata.externalSystemLog;
		HibernateQuery<BCcExternalSystemLogEO> query = createDetachedQueryFrom(metadata);

		if (aExternalSystemId != null) {
			query.where(metadata.externalSystem.externalSystemId.eq(aExternalSystemId));
		}
		if (aExternalSystemCode != null) {
			query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aExternalSystemOperationType != null) {
			query.where(metadata.operationType.eq(aExternalSystemOperationType));
		}
		if (aExternalSystemOperationStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.operationState, aExternalSystemOperationStateCollection, false));
		}

		if (aDocumentExist != null) {
			if (aDocumentExist) {
				query.where(metadata.document.isNotNull());
			}
			else {
				query.where(metadata.document.isNull());
			}
		}

		if (aUnusedLogs != null) {

			List<HibernateQuery<BCcDataId>> expressionList = EXTERNAL_SYSTEM_LOG_REFERENCE_HOLDER_LIST.stream()
					.map(e -> createExternalSystemLogSubQuery(metadata, e))
					.collect(Collectors.toList());

			if (aUnusedLogs) {
				expressionList.forEach(e -> query.where(e.notExists()));
			}
			else {
				BooleanBuilder booleanBuilder = new BooleanBuilder();
				expressionList.forEach(e -> booleanBuilder.or(e.exists()));

				query.where(booleanBuilder.getValue());
			}
		}

		if (aPerformedAtStartDate != null || aPerformedAtEndDate != null) {
			query.where(metadata.performedAt.between(aPerformedAtStartDate, aPerformedAtEndDate));
		}

		List<BCcExternalSystemLogEO> list = findAll(query, aStartIndex, aRecordCount);
		return list;
	}

	private HibernateQuery<BCcDataId> createExternalSystemLogSubQuery(
			BCcgExternalSystemLogEOMetadata aExternalSystemLogMetadata,
			BCcExternalSystemLogReferenceHolder<?> aExternalSystemLogReferenceHolder) {

		HibernateQuery<BCcDataId> query = createDetachedQuery()
				.from(aExternalSystemLogReferenceHolder.getExternalSystemLogRelatedEntity())
				.select(aExternalSystemLogReferenceHolder.getEntityIdMetadata());

		query.where(aExternalSystemLogReferenceHolder.getExternalSystemLogReferenceMetadata().eq(aExternalSystemLogMetadata));

		if (aExternalSystemLogReferenceHolder.getParentExternalSystemLogReferenceIdMetadata() != null) {
			query.where(aExternalSystemLogReferenceHolder.getParentExternalSystemLogReferenceIdMetadata().eq(
					aExternalSystemLogReferenceHolder.getEntityIdMetadata()));
		}

		return query;
	}

	@Override
	public List<BCcDataId> getExternalSystemLogIdList(
			String aExternalSystemCode,
			BCnExternalSystemOperationType aExternalSystemOperationType,
			Collection<BCnExternalSystemOperationState> aExternalSystemOperationStateCollection,
			BCcDateRange aPerformedAt,
			Collection<BCcDataId> aExternalSystemLogItemMarketMandantIdCollection) {

		BCcgExternalSystemLogEOMetadata metadata = BCcgExternalSystemLogEOMetadata.externalSystemLog;
		HibernateQuery<BCcExternalSystemLogEO> query = createDetachedQueryFrom(metadata);

		if (aExternalSystemCode != null) {
			query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aExternalSystemOperationType != null) {
			query.where(metadata.operationType.eq(aExternalSystemOperationType));
		}
		if (aExternalSystemOperationStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.operationState, aExternalSystemOperationStateCollection, false));
		}
		if (aPerformedAt != null) {
			query.where(metadata.performedAt.between(aPerformedAt));
		}

		if (aExternalSystemLogItemMarketMandantIdCollection != null) {
			BCcgExternalSystemLogItemEOMetadata externalSystemLogItemMetadata = BCcgExternalSystemLogItemEOMetadata.externalSystemLogItem;
			HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(externalSystemLogItemMetadata);

			subQuery.where(externalSystemLogItemMetadata.externalSystemLog.eq(metadata));
			subQuery.where(externalSystemLogItemMetadata.marketMandant.marketMandantId.in(
					aExternalSystemLogItemMarketMandantIdCollection,
					false));
			query.where(subQuery.select(externalSystemLogItemMetadata.externalSystemLogItemId).exists());
		}

		List<BCcDataId> list = findAll(query.select(metadata.externalSystemLogId));
		return list;
	}

	@Override
	public Map<BCcDataId, Set<BCcDataId>> getExternalSystemLogMarketMandantMap(Collection<BCcDataId> aExternalSystemLogIdCollection) {

		BCcgExternalSystemLogItemEOMetadata metadata = BCcgExternalSystemLogItemEOMetadata.externalSystemLogItem;
		HibernateQuery<Object[]> query = createDetachedQueryFrom(metadata);

		if (aExternalSystemLogIdCollection != null) {
			query.where(metadata.externalSystemLog.externalSystemLogId.in(aExternalSystemLogIdCollection, false));
		}
		query.where(metadata.marketMandant.isNotNull());
		query.groupBy(metadata.marketMandant.marketMandantId, metadata.externalSystemLog.externalSystemLogId);

		List<Tuple> tuples = findAll(query.select(
				metadata.marketMandant.marketMandantId,
				metadata.externalSystemLog.externalSystemLogId).distinct());

		Map<BCcDataId, Set<BCcDataId>> map = tuples.stream().collect(Collectors.groupingBy(
				aTuple -> aTuple.get(metadata.marketMandant.marketMandantId),
				Collectors.mapping(aTuple -> aTuple.get(metadata.externalSystemLog.externalSystemLogId), Collectors.toSet())));

		return map;
	}

	@Override
	public BCcExternalSystemLogItemEO getExternalSystemLogItem(BCcDataId aExternalSystemLogItemId, LockMode aLockMode) {
		BCcExternalSystemLogItemEO externalSystemLogItemEO = resolveData(
				BCcExternalSystemLogItemEO.class,
				aExternalSystemLogItemId,
				aLockMode);
		return externalSystemLogItemEO;
	}

	@Override
	public BCcExternalSystemLogItemEO insertExternalSystemLogItem(BCcExternalSystemLogItemEO aExternalSystemLogItemEO) {
		BCcExternalSystemLogItemEO externalSystemLogItemEO = insertData(aExternalSystemLogItemEO, true);
		externalSystemLogItemEO.getExternalSystemLog().getExternalSystemLogItemCollection().add(externalSystemLogItemEO);

		return externalSystemLogItemEO;
	}

	@Override
	public BCcExternalSystemLogItemEO findExternalSystemLogItem(
			BCcDataId aExternalSystemLogId,
			BCcDataId aMarketMandantId,
			String aDataContextCode) {

		BCcgExternalSystemLogItemEOMetadata metadata = BCcgExternalSystemLogItemEOMetadata.externalSystemLogItem;
		HibernateQuery<BCcExternalSystemLogItemEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalSystemLog.externalSystemLogId.eq(aExternalSystemLogId));
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.dataContextCode.eq(aDataContextCode));

		BCcExternalSystemLogItemEO externalSystemLogItemEO = findUniqueByQuery(query, false);
		return externalSystemLogItemEO;
	}

	private static final class BCcExternalSystemLogReferenceHolder<T extends EntityPath<?>> {

		private final T externalSystemLogRelatedEntity;
		private final Function<T, BCcgDataIdMetadata> entityIdResolver;
		private final Function<T, BCcgExternalSystemLogEOMetadata> externalSystemLogReferenceResolver;
		private final Function<T, BCcgDataIdMetadata> dependentExternalSystemLogReferenceIdMetadataResolver;

		private BCcExternalSystemLogReferenceHolder(
				T aExternalSystemLogRelatedEntity,
				Function<T, BCcgDataIdMetadata> aEntityIdResolver,
				Function<T, BCcgExternalSystemLogEOMetadata> aExternalSystemLogReferenceResolver,
				Function<T, BCcgDataIdMetadata> aDependentExternalSystemLogReferenceIdMetadataResolver) {

			externalSystemLogRelatedEntity = aExternalSystemLogRelatedEntity;
			entityIdResolver = aEntityIdResolver;
			externalSystemLogReferenceResolver = aExternalSystemLogReferenceResolver;
			dependentExternalSystemLogReferenceIdMetadataResolver = aDependentExternalSystemLogReferenceIdMetadataResolver;
		}

		public T getExternalSystemLogRelatedEntity() {
			return externalSystemLogRelatedEntity;
		}

		public BCcgDataIdMetadata getEntityIdMetadata() {
			return entityIdResolver.apply(externalSystemLogRelatedEntity);
		}

		public BCcgExternalSystemLogEOMetadata getExternalSystemLogReferenceMetadata() {
			return externalSystemLogReferenceResolver.apply(externalSystemLogRelatedEntity);
		}

		public BCcgDataIdMetadata getParentExternalSystemLogReferenceIdMetadata() {
			return dependentExternalSystemLogReferenceIdMetadataResolver.apply(externalSystemLogRelatedEntity);
		}

	}

}
