package com.bcpraha.prj.hdsm.dal.dao.anfrage;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;


import java.util.List;

import javax.persistence.ParameterMode;
import javax.persistence.StoredProcedureQuery;

import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.common.BCnTrueFalseUndefined;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.*;

import org.apache.commons.lang3.math.NumberUtils;
import org.hibernate.criterion.CriteriaSpecification;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;

import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import org.hibernate.sql.JoinType;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;
import org.hibernate.type.Type;
import org.springframework.stereotype.Repository;


import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.criterion.BCsSqlProjections;
import com.bcpraha.common.hibernate.filter.builder.BCsFilterDAOHelper;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcSingleLeftFieldValue;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.common.to.grid.BCiHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.dal.common.utils.BCsFilterUtils;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.meinefzg.BCcVBdMeineFahrzeugeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCsEOAliases;


/**
 * <p>
 * Title: {@link BCcAnfrageDAO}
 * </p>
 * <p>
 * Description: AnfrageDAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-05-2023 17:03
 */
@Repository
public class BCcAnfrageDAO extends BCcCommonDAO implements BCiAnfrageDAO {


	@Override
	public List<BCcKulanzBemerkungEO> getKulanzBemerkungList(Long aIdAnfrage, Boolean aIstHaendler) {
		DetachedCriteria criteria = getKulanzBemerkungCrieria(aIstHaendler);

		criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_BEMERKUNG_EO.KULANZ + "." + BCcgEOMetadata.KULANZ_EO.ID_KULANZ, aIdAnfrage));

		List<BCcKulanzBemerkungEO> resultList = this.findAll(criteria);

		return resultList;
	}

	@Override
	public Long getLatestIdKulanzBemerkung(Long aIdAnfrage) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzBemerkungEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_BEMERKUNG_EO.KULANZ + "." + BCcgEOMetadata.KULANZ_EO.ID_KULANZ, aIdAnfrage));
		criteria.setProjection(Projections.max(BCcgEOMetadata.KULANZ_BEMERKUNG_EO.ID_KULANZ_BEMERKUNG));

		Long maxIdKulanzBemerkung = this.findUniqueResult(criteria);
		return maxIdKulanzBemerkung;
	}

	private DetachedCriteria getKulanzBemerkungCrieria(Boolean aIstHaendler) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzBemerkungEO.class);
		criteria.createAlias(BCcgEOMetadata.KULANZ_BEMERKUNG_EO.DOKUMENT, BCsEOAliases.DOKUMENT_ALIAS, JoinType.LEFT_OUTER_JOIN);
		criteria.createAlias(BCcgEOMetadata.KULANZ_BEMERKUNG_EO.CREATE_USER, BCsEOAliases.CREATE_USER_ALIAS, JoinType.LEFT_OUTER_JOIN);

		criteria.createAlias(
				BCcgEOMetadata.KULANZ_BEMERKUNG_EO.KULANZ_BEMERKUNG_FUER,
				BCsEOAliases.KULANZ_BEMERKUNG_FUER_ALIAS,
				JoinType.LEFT_OUTER_JOIN);
		criteria.createAlias(
				BCsEOAliases.KULANZ_BEMERKUNG_FUER_ALIAS + "." + BCcgEOMetadata.KULANZ_BEMERKUNG_FUER_EO.BENUTZER_GRP,
				BCsEOAliases.BENUTZER_GRP_2_ALIAS,
				JoinType.LEFT_OUTER_JOIN);

		criteria.addOrder(Order.desc(BCcgEOMetadata.KULANZ_BEMERKUNG_EO.CREATE_DATE));

		if (aIstHaendler) {
			criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_BEMERKUNG_EO.WER_KANN_SEHEN, BCnAdminInternAllClassification.ALL));
		} else {

			criteria.add(Restrictions.or(
					Restrictions.eq(BCcgEOMetadata.KULANZ_BEMERKUNG_EO.WER_KANN_SEHEN, BCnAdminInternAllClassification.ALL),
					Restrictions.eq(BCcgEOMetadata.KULANZ_BEMERKUNG_EO.WER_KANN_SEHEN, BCnAdminInternAllClassification.INTERN)));
		}

		criteria.setResultTransformer(CriteriaSpecification.DISTINCT_ROOT_ENTITY);

		return criteria;
	}


	@Override
	public BCcKulanzEO getAnfrageFullEntity(Long aIdAnfrage){
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEO.class,BCsEOAliases.KULANZ_ALIAS);
		criteria.createAlias(BCsEOAliases.KULANZ_ALIAS + "." +BCcgEOMetadata.KULANZ_EO.KULANZ_ANLASS, BCsEOAliases.KULANZ_ANLASS_ALIAS);
		criteria.createAlias(BCsEOAliases.KULANZ_ANLASS_ALIAS + "." + BCcgEOMetadata.KULANZ_ANLASS_EO.KULANZ_TYP, BCsEOAliases.KULANZ_TYP_ALIAS);
		criteria.createAlias(BCsEOAliases.KULANZ_ALIAS + "." + BCcgEOMetadata.KULANZ_EO.KULANZ_ANLASS_LOESUNG, BCsEOAliases.KULANZ_ANLASS_LOESUNG_ALIAS, JoinType.LEFT_OUTER_JOIN);
		criteria.createAlias(BCsEOAliases.KULANZ_ALIAS + "." + BCcgEOMetadata.KULANZ_EO.HAENDLER, BCsEOAliases.HAENDLER_ALIAS, JoinType.LEFT_OUTER_JOIN);
		criteria.createAlias(BCsEOAliases.KULANZ_ALIAS + "." + BCcgEOMetadata.KULANZ_EO.BENUTZER_GRP, BCsEOAliases.BENUTZER_GRP_ALIAS);
		criteria.createAlias(BCsEOAliases.KULANZ_ALIAS + "." + BCcgEOMetadata.KULANZ_EO.BENUTZER_ALS_FREIGEGEBEN, BCsEOAliases.BENUTZER_ALS_FREIGEGEBEN_ALIAS, JoinType.LEFT_OUTER_JOIN);
		criteria.createAlias(BCsEOAliases.KULANZ_ALIAS + "." + BCcgEOMetadata.KULANZ_EO.BENUTZER_ALS_VKF_BEARBEITER, BCsEOAliases.BENUTZER_ALS_VKF_BEARBEITER_ALIAS, JoinType.LEFT_OUTER_JOIN);
		criteria.createAlias(BCsEOAliases.KULANZ_ALIAS + "." + BCcgEOMetadata.KULANZ_EO.BENUTZER_GRP_ALS_ZUSTANDIG, BCsEOAliases.BENUTZER_GRP_ALS_ZUSTANDIG_ALIAS, JoinType.LEFT_OUTER_JOIN);
		criteria.createAlias(BCsEOAliases.KULANZ_ALIAS + "." + BCcgEOMetadata.KULANZ_EO.CREATE_USER, BCsEOAliases.CREATE_USER_ALIAS, JoinType.LEFT_OUTER_JOIN);
		criteria.createAlias(BCsEOAliases.HAENDLER_ALIAS + "." + BCcgEOMetadata.HAENDLER_EO.DISTRIKT, BCsEOAliases.DISTRKT_ALIAS, JoinType.LEFT_OUTER_JOIN);
		criteria.createAlias(BCsEOAliases.DISTRKT_ALIAS + "." + BCcgEOMetadata.DISTRIKT_EO.REGION, BCsEOAliases.REGION_ALIAS, JoinType.LEFT_OUTER_JOIN);
		criteria.add(Restrictions.idEq(aIdAnfrage));

		BCcKulanzEO result = this.findUniqueResult(criteria);
		return result;
	}

	@Override
	public List<BCiKulanzquoteBrowseViewItemOTO> getKulanzquoteItemList(BCiDataFilterITO<?> aDataFilter, Integer aJahr) {

	  DetachedCriteria criteria =	resolveKulanzquoteBrowseCriteria(aDataFilter,aJahr);


		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdKulanzquoteBrowseViewItemOTO.class));
		List<BCiKulanzquoteBrowseViewItemOTO> list = findByCriteria(criteria, aDataFilter);

		return list;
	}

	@Override
	public Long getKulanzquoteItemCount(BCiDataFilterITO<?> aDataFilter) {
		BCcKulanzquoteForGridCriteriaBuilder criteriaBuilder = new BCcKulanzquoteForGridCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, false);
		return this.getCount(criteria);
	}

	@Override
	public List<BCiAnfrageBrowseViewItemOTO> getBrowseItemList(BCiDataFilterITO<?> aDataFilter, Long aIdBenutzer) {
		DetachedCriteria criteria = this.resolveBrowseCriteria(aDataFilter, aIdBenutzer);
		BCsFilterDAOHelper.addOrder(criteria, aDataFilter);

		//criteria.setResultTransformer(Transformers.aliasToBean(BCcgdAnfrageBrowseViewItemOTO.class));

		@SuppressWarnings("unchecked")
		List<BCiAnfrageBrowseViewItemOTO> list = (List<BCiAnfrageBrowseViewItemOTO>) this.getSafeHibernateTemplate().findByCriteria(
				criteria,
				aDataFilter.getStartIndex(),
				aDataFilter.getRecordCount());

		return list;
	}




	@Override
	public Long getBrowseTotalCountOfItems(BCiDataFilterITO<?> aDataFilter, Long aBenutzerId) {
			DetachedCriteria criteria = this.resolveBrowseCriteria(aDataFilter, aBenutzerId);
			return this.getCount(criteria);
	}

	private DetachedCriteria resolveKulanzquoteBrowseCriteria(final BCiDataFilterITO<?> aDataFilter,
			final Integer aJahr){

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVBdKulanzquoteEO.class, BCsEOAliases.KULANZQUOTE_ALIAS);

		List<String> requestedFields = BCsFilterUtils.convertFields2FieldNames(aDataFilter.getFields(), true);

		ProjectionList projectionList = Projections.projectionList();

		projectionList.add(
				Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.ID_HAENDLER)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.ID_HAENDLER);

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.ACTIVE)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.IS_ACTIVE)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.ACTIVE);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.NEUWAGEN_HAENDLER)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.IS_NEUWAGEN_HAENDLER)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.NEUWAGEN_HAENDLER);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.REGION)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.REGION)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.REGION);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.DISTRIKT)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.DISTRIKT)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.DISTRIKT);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LEITER)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.DISTRIKT_LEITER)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.DISTRIKT_LEITER);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAENDLER_ART)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_ART);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAENDLER_NUMMER)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NUMMER);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAENDLER_NAME)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAENDLER_ORT)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAENDLER_ORT);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAUPT_HAENDLER_NUMMER)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NUMMER)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAUPT_HAENDLER_NAME)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_HAENDLER_NAME);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAUPT_POOLING_HAENDLER_NUMMER)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NUMMER);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HAUPT_POOLING_HAENDLER_NAME)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HAUPT_POOLING_HAENDLER_NAME);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.JVZ)) {
			projectionList.add(
					Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.JVZ)),
					BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.JVZ);
		}

		//if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR))
		projectionList.add(
				Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.JVZ_VORJAHR)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR);


		projectionList.add(
				Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.JVZ_JAHR)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.JVZ_JAHR);

		projectionList.add(
				Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.JVZ_VOR_JAHR_JAHR)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.JVZ_VORJAHR_JAHR);

		projectionList.add(
				Projections.property(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HDL_GRP_JAHR)),
				BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.HDL_GRP_JAHR);


		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.ANZAHL_KULANZ)) {

			var sql = ANZAHL_KULANZ_CLAUSE;
			sql= String.format(sql,aJahr);

			projectionList.add(BCsSqlProjections.sqlProjection(sql,BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.ANZAHL_KULANZ,StandardBasicTypes.LONG)
					,BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.ANZAHL_KULANZ);

			setRestrictionsEqualForExpressionColumn(criteria,aDataFilter,BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.ANZAHL_KULANZ,sql);

			if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.QUOTE)){
				var sqlQ = QUOTE_CLAUSE;
				sqlQ= String.format(sqlQ,aJahr);

				projectionList.add(BCsSqlProjections.sqlProjection(sqlQ,BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.QUOTE,StandardBasicTypes.BIG_DECIMAL)
						,BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.QUOTE);

				setRestrictionsEqualForExpressionColumn(criteria,aDataFilter,BCcgTOMetadata.ANFRAGE_KULANZQUOTE_BROWSE_VIEW_ITEM_OTO.QUOTE,sqlQ);
			}



		}
		criteria.add(Restrictions.eq(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.JVZ_JAHR),aJahr));
		criteria.add(Restrictions.eq(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.JVZ_VOR_JAHR_JAHR),aJahr -1));
		criteria.add(Restrictions.eq(resolvePropertyName(BCsEOAliases.KULANZQUOTE_ALIAS, BCcgEOMetadata.V_BD_KULANZQUOTE_EO.HDL_GRP_JAHR),aJahr));
		criteria.setProjection(projectionList);
		BCsFilterDAOHelper.addFilterCriteria(criteria, aDataFilter);
		return criteria;
	}


	private void setRestrictionsEqualForExpressionColumn(final DetachedCriteria aCriteria,BCiDataFilterITO<?> aDataFilter,String aPropertyName,String aSqlClause){
		BCcSingleLeftFieldValue leftFieldValue = new BCcSingleLeftFieldValue();
		leftFieldValue.setFieldName(aPropertyName);
		@SuppressWarnings("unchecked")
		BCcFilterBinaryCondition<Boolean> logicalNode = (BCcFilterBinaryCondition<Boolean>) BCsFilterUtils.findLogicalNodeInFilter(
				aDataFilter,
				leftFieldValue);
		if (logicalNode != null) {
			BCsFilterUtils.removeLogicalNodeInFilter((BCiHdsmDataFilterITO) aDataFilter, leftFieldValue);

			if (((BCcSingleRightValue<Boolean>) logicalNode.getRightValue()).getValue() != null) {
				aCriteria.add(Restrictions.sqlRestriction((aSqlClause) + "=" +((BCcSingleRightValue<Boolean>) logicalNode.getRightValue()).getValue() ));
			}
			else {
				throw BCsExceptionFactory.localizableException(
						BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("$$Filtering for null value is not enabled for the selected field/fields.##")),
						null,
						BCnMessageType.WARNING);
			}
		}
	}

	private static final String ANZAHL_KULANZ_CLAUSE = "(select count(*) from " + BCcgDbMetadata.KULANZ_ENTITY.ENTITY_NAME +"  "+BCsEOAliases.KULANZ_ALIAS+" \n"
			+ "    where YEAR(" +BCsEOAliases.KULANZ_ALIAS+".CREATE_DATE)=(%s) and " +BCsEOAliases.KULANZ_ALIAS+".ID_HAENDLER ={alias}.ID_HAENDLER)";

	private static final String  QUOTE_CLAUSE = "(CASE WHEN ISNULL({alias}.JVZ,0) <> 0  THEN (("+ANZAHL_KULANZ_CLAUSE+") / {alias}.JVZ) else 0 end)";

	private DetachedCriteria resolveBrowseCriteria(
			final BCiDataFilterITO<?> aDataFilter,
			final Long aIdBenutzerGrp
	) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVBdKulanzEO.class, BCsEOAliases.KULANZ_ALIAS);

		List<String> requestedFields = BCsFilterUtils.convertFields2FieldNames(aDataFilter.getFields(), true);

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.ID_KULANZ),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ID_ANFRAGE);

		projectionList.add(
				Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.ID_ZUSTANDIG_BENUTZER_GRP),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ID_ZUSTANDIG);

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.IST_NEU_FUER_ADMIN)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.IST_NEU_FUER_ADMIN),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.IST_NEU_FUER_ADMIN);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.IST_MIT_KULANZ)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.IST_MIT_KULANZ),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.IST_MIT_KULANZ);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ANFRAGE_NR)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.ANFRAGE_NR),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ANFRAGE_NR);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ANFRAGE_TYP)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.ANFRAGE_TYP),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ANFRAGE_TYP);

			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.ID_ANFRAGE_TYPE),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ID_ANFRAGE_TYP);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ANLASS)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.ANLASS),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ANLASS);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.REGION)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.REGION),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.REGION);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.DISTRIKT)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.DISTRIKT),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.DISTRIKT);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.DLV)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.DLV),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.DLV);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.STATUS)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.STATUS),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.STATUS);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.HAENDLER_NAME),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.HAENDLER_NAME);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.HDL_NR)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.HDL_NR),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.HDL_NR);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.HDL_ORT)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.HDL_ORT),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.HDL_ORT);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ZUSTANDIG_BENUTZER_GRP_NAME)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.ZUSTANDIG_BENUTZER_GRP_NAME),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ZUSTANDIG_BENUTZER_GRP_NAME);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.BEARBEITER)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.BEARBEITER),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.BEARBEITER);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.KULANZ_CORE)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.KULANZ_CORE),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.KULANZ_CORE);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.OFFER_FREIGABE)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.OFFER_FREIGABE),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.OFFER_FREIGABE);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.LESEBESTAETIGUNG_FEHLT_VON)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.LESEBESTAETIGUNG_FEHLT_VON),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.LESEBESTAETIGUNG_FEHLT_VON);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.IST_STATUS_FINAL)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.IST_STATUS_FINAL),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.IST_STATUS_FINAL);
		}

		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ERSTELLT_ROLLE)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.ERSTELLT_ROLLE),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ERSTELLT_ROLLE);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ERSTELLT_DURCH)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.ERSTELLT_DURCH),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ERSTELLT_DURCH);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ERSTELLT_AM)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.ERSTELLT_AM),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ERSTELLT_AM);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.GEAENDERT_DURCH)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.GEAENDERT_DURCH),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.GEAENDERT_DURCH);
		}
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.GEAENDERT_AM)) {
			projectionList.add(
					Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.GEAENDERT_AM),
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.GEAENDERT_AM);
		}

		// =========================================================================================
		/* Bemerkung zu lesen tables */
		/*
		 * This field is really a special case, it is calculated according to the logic below (if there
		 * exists some record in the materialized view BCcVKulanzNeueBemerkungEO for the actually logged
		 * user role then the Kulanz contains at least one un-read comment for the current user group).
		 * That's why we completely remove the filtering condition above this field and do the filtering
		 * logic manually. Also projection is implemented manually in comparison with other fields in
		 * Kulanz browse.
		 */
		// =========================================================================================
		if (requestedFields.contains(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ZU_LESEN)) {
			criteria.createAlias(
					BCcgEOMetadata.V_BD_KULANZ_EO.KULANZ_NEUE_BEMERKUNG,
					BCsEOAliases.NEUE_BEMERKUNGEN_ALIAS,
					JoinType.LEFT_OUTER_JOIN,
					Restrictions.eq(
							BCcgEOMetadata.KULANZ_NEUE_BEMERKUNG_EO.BENUTZER_GRP + "." + BCcgEOMetadata.ROLLE_EO.ID_ROLLE,
							aIdBenutzerGrp));

			projectionList.add(BCsSqlProjections.sqlProjection(
					"CASE WHEN {" + BCsEOAliases.NEUE_BEMERKUNGEN_ALIAS + "." + BCcgEOMetadata.KULANZ_NEUE_BEMERKUNG_EO.BENUTZER_GRP + "."
							+ BCcgEOMetadata.ROLLE_EO.ID_ROLLE + "} IS NOT NULL THEN 1 ELSE 0 END",
					BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ZU_LESEN,
					StandardBasicTypes.BOOLEAN), BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ZU_LESEN);

			BCcSingleLeftFieldValue leftFieldValue = new BCcSingleLeftFieldValue();
			leftFieldValue.setFieldName(BCcgTOMetadata.ANFRAGE_ANFRAGE_BROWSE_VIEW_ITEM_OTO.ZU_LESEN);
			@SuppressWarnings("unchecked")
			BCcFilterBinaryCondition<Boolean> logicalNode = (BCcFilterBinaryCondition<Boolean>) BCsFilterUtils.findLogicalNodeInFilter(
					aDataFilter,
					leftFieldValue);

			if (logicalNode != null) {
				BCsFilterUtils.removeLogicalNodeInFilter((BCiHdsmDataFilterITO) aDataFilter, leftFieldValue);

				if (((BCcSingleRightValue<Boolean>) logicalNode.getRightValue()).getValue() != null
						&& ((BCcSingleRightValue<Boolean>) logicalNode.getRightValue()).getValue()) {
					criteria.add(Restrictions.eq(BCsEOAliases.NEUE_BEMERKUNGEN_ALIAS + "." + BCcgEOMetadata.KULANZ_NEUE_BEMERKUNG_EO.BENUTZER_GRP + "."
							+ BCcgEOMetadata.ROLLE_EO.ID_ROLLE, aIdBenutzerGrp));
				}
				else if (((BCcSingleRightValue<Boolean>) logicalNode.getRightValue()).getValue() != null) {
					criteria.add(Restrictions.isNull(BCsEOAliases.NEUE_BEMERKUNGEN_ALIAS + "." + BCcgEOMetadata.KULANZ_NEUE_BEMERKUNG_EO.BENUTZER_GRP
							+ "." + BCcgEOMetadata.ROLLE_EO.ID_ROLLE));
				}
				else {
					throw BCsExceptionFactory.localizableException(
							BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("$$Filtering for null value is not enabled for the selected field/fields.##")),
							null,
							BCnMessageType.WARNING);
				}
			}
		}

		criteria.setProjection(projectionList);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdAnfrageBrowseViewItemOTO.class));
		// apply the filters
		BCsFilterDAOHelper.addFilterCriteria(criteria, aDataFilter);


		return criteria;
	}

	@Override
	public List<BCiCommonString4ComboOTO> getKulanzTypList4Combo() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzTypEO.class);

		ProjectionList pl = Projections.projectionList();
		pl.add(Projections.property(BCcgEOMetadata.KULANZ_TYP_EO.BEZEICHNUNG), BCcgTOMetadata.COMMON_COMMON_STRING4_COMBO_OTO.TEXT);

		criteria.setProjection(pl);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCommonString4ComboOTO.class));
		criteria.addOrder(Order.asc(BCcgEOMetadata.KULANZ_TYP_EO.BEZEICHNUNG));

		List<BCiCommonString4ComboOTO> result = this.findAll(criteria);
		return result;
	}

	@Override
	public BCcKulanzEO getAnfrageEntity(Long aIdAnfrage) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEO.class, "kulanz");
		criteria.add(Restrictions.eq(resolvePropertyName("kulanz", BCcgEOMetadata.KULANZ_EO.ID_KULANZ), aIdAnfrage));
		return findUniqueResult(criteria, true);
	}

	@Override
	public List<BCiAnfrageHistorieItemOTO> getAnfrageHistoryList(final BCiAnfrageBasicInfoRequestITO aRequest) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVKulanzHistorieEO.class);

		criteria.add(Restrictions.eq(BCcgEOMetadata.V_KULANZ_HISTORIE_EO.ID_KULANZ, aRequest.getIdAnfrage()));

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(BCcgEOMetadata.V_KULANZ_HISTORIE_EO.ID_KULANZ),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_HISTORIE_ITEM_OTO.ID_ANFRAGE);
		projectionList.add(
				Projections.property(BCcgEOMetadata.V_KULANZ_HISTORIE_EO.TYP_BEZEICHNUNG),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_HISTORIE_ITEM_OTO.TYP_BEZEICHNUNG);
		projectionList.add(
				Projections.property(BCcgEOMetadata.V_KULANZ_HISTORIE_EO.ANLASS_BEZEICHNUNG),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_HISTORIE_ITEM_OTO.ANLASS_BEZEICHNUNG);
		projectionList.add(
				Projections.property(BCcgEOMetadata.V_KULANZ_HISTORIE_EO.STATUS),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_HISTORIE_ITEM_OTO.STATUS);
		projectionList.add(
				Projections.property(BCcgEOMetadata.V_KULANZ_HISTORIE_EO.ZUSTANDIG_BENUTZER_GRP_NAME),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_HISTORIE_ITEM_OTO.ZUSTANDIG_BENUTZER_GRP_NAME);
		projectionList.add(
				Projections.property(BCcgEOMetadata.V_KULANZ_HISTORIE_EO.VKF_BEARBEITER),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_HISTORIE_ITEM_OTO.VKF_BEARBEITER);
		projectionList.add(
				Projections.property(BCcgEOMetadata.V_KULANZ_HISTORIE_EO.OFFENE_FREIGABE),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_HISTORIE_ITEM_OTO.OFFENE_FREIGABE);
		projectionList.add(
				Projections.property(BCcgEOMetadata.V_KULANZ_HISTORIE_EO.USER_NAME),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_HISTORIE_ITEM_OTO.USER_NAME);
		projectionList.add(
				Projections.property(BCcgEOMetadata.V_KULANZ_HISTORIE_EO.CREATE_DATE),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_HISTORIE_ITEM_OTO.CREATE_DATE);
		projectionList.add(
				Projections.property(BCcgEOMetadata.V_KULANZ_HISTORIE_EO.LOESUNG),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_HISTORIE_ITEM_OTO.LOESUNG);

		criteria.setProjection(projectionList);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdAnfrageHistorieItemOTO.class));
		criteria.addOrder(Order.desc(BCcgEOMetadata.V_KULANZ_HISTORIE_EO.CREATE_DATE));

		List<BCiAnfrageHistorieItemOTO> result = this.findAll(criteria);
		return result;
	}

	@Override
	public void updateAnfrage(BCcKulanzEO aAnfrageEntity) {
		updateData(aAnfrageEntity);
	}

	@Override
	public boolean isAnfrageInUse(Long aIdAnfrageAnlass) {
		return false;
	}

	@Override
	public void deleteAnfrageAnlassEntity(BCcKulanzEO aAnfrageEO) {
		deleteData(aAnfrageEO);
	}


	@Override
	public List<Integer> getKulanzQuoteJahrCombo() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEO.class);
		criteria.setProjection(Projections.sqlProjection("YEAR(CREATE_DATE) as year", new String[]{"year"}, new Type[]{ StandardBasicTypes.INTEGER}));
		criteria.setResultTransformer(CriteriaSpecification.DISTINCT_ROOT_ENTITY);
		List<Integer> distinctYears = this.findAll(criteria);
		return distinctYears;
	}

	@Override
	public List<BCcKulanzEinzelfreigabeEO> getFreigabeList(final Long aIdAKulanz) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEinzelfreigabeEO.class);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EINZELFREIGABE_EO.BENUTZER_GRP, BCsEOAliases.BENUTZER_GRP_ALIAS);
		criteria.createAlias(
				BCcgEOMetadata.KULANZ_EINZELFREIGABE_EO.BENUTZER_ALS_ERFASST_VON,
				BCsEOAliases.BENUTZER_ALIAS,
				JoinType.LEFT_OUTER_JOIN);

		criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_EINZELFREIGABE_EO.KULANZ + "." + BCcgEOMetadata.KULANZ_EO.ID_KULANZ, aIdAKulanz));

		criteria.addOrder(Order.asc(BCsEOAliases.BENUTZER_GRP_ALIAS + "." + BCcgEOMetadata.ROLLE_EO.BEZEICHNUNG));

		List<BCcKulanzEinzelfreigabeEO> result = this.findAll(criteria);
		return result;
	}

	@Override
	public BCcKulanzEinzelfreigabeEO getFreigabeEntity(final Long aIdKulanzEinzelfreigabe) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEinzelfreigabeEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_EINZELFREIGABE_EO.ID_KULANZ_EINZELFREIGABE, aIdKulanzEinzelfreigabe));
		return findUniqueByCriteria(BCcKulanzEinzelfreigabeEO.class,true,criteria);
	}

	@Override
	public void updateKulanzEinzelfreigabe(final BCcKulanzEinzelfreigabeEO aFreigabeEntity) {
		this.getSafeHibernateTemplate().save(aFreigabeEntity);
		this.getSafeHibernateTemplate().flush();
	}

	@Override
	public boolean isFreigabeAvailableFor(
			long aIdKulanz, List<BCnTrueFalseUndefined> aEinzelFrgabeList, boolean aIsAll) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEinzelfreigabeEO.class, BCsEOAliases.KULANZ_EINZELFREIGABE_ALIAS);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EINZELFREIGABE_EO.KULANZ, BCsEOAliases.KULANZ_ALIAS);
		criteria.add(Restrictions.eq(BCsEOAliases.KULANZ_ALIAS + "." + BCcgEOMetadata.KULANZ_EO.ID_KULANZ, aIdKulanz));

		if (!aIsAll) {
			Criterion[] conditions = new Criterion[2];
			var index = 0;
			for (BCnTrueFalseUndefined item : aEinzelFrgabeList) {
				conditions[index] = Restrictions.eq(
						BCsEOAliases.KULANZ_EINZELFREIGABE_ALIAS + "." + BCcgEOMetadata.KULANZ_EINZELFREIGABE_EO.EINZELFREIGABE, item);
				index++;
			}
			if (aEinzelFrgabeList.size() > 1)
				criteria.add(Restrictions.or(conditions));
			else
				criteria.add(conditions[0]);
		}


		List<BCcKulanzEinzelfreigabeEO> result = findAll(criteria);

		if (aIsAll)
			return result.size() == result.stream().filter(r -> r.getEinzelfreigabe().equals(aEinzelFrgabeList.get(0))).count();
		else {
			return !result.isEmpty();
		}
	}

	@Override
	public List<BCiCommonLongAndStringOTO> getExistingAnfrageForCombo(String aAnfrageLike) {

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter(
				null,
				null,
				0,
				0);

		DetachedCriteria criteria = this.resolveBrowseCriteria(filter, null);

		if (org.springframework.util.StringUtils.hasText(aAnfrageLike)) {
			criteria.add(Restrictions.ilike(BCcgEOMetadata.V_BD_KULANZ_EO.ANFRAGE_NR, aAnfrageLike, MatchMode.START));
		}

		criteria.addOrder(Order.asc(BCcgEOMetadata.V_BD_KULANZ_EO.ANFRAGE_NR));

		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.ID_KULANZ), BCcgTOMetadata.COMMON_COMMON_LONG_AND_STRING_OTO.ID);
		projectionList.add(Projections.property(BCcgEOMetadata.V_BD_KULANZ_EO.ANFRAGE_NR), BCcgTOMetadata.COMMON_COMMON_LONG_AND_STRING_OTO.TEXT);

		criteria.setProjection(projectionList);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCommonLongAndStringOTO.class));

		List<BCiCommonLongAndStringOTO> result = this.findAll(criteria);

		return result;
	}

	@Override
	public List<BCiAnfrageAnlassComboOTO> getAnlassListCombo(Long aIdBenutzerGrp, BCnAnfrageTypProgramCode aAnfrageTyp) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzAnlassEO.class);
		criteria.createAlias(BCcgEOMetadata.KULANZ_ANLASS_EO.KULANZ_TYP, BCsEOAliases.KULANZ_TYP_ALIAS);

		if (aIdBenutzerGrp != null) {
			criteria.createAlias(BCcgEOMetadata.KULANZ_ANLASS_EO.KULANZ_ANLASS_ERSTELLUNG_LIST, BCsEOAliases.BENUTZER_GRP_ALIAS);
			criteria.add(Restrictions.eq(
					BCsEOAliases.BENUTZER_GRP_ALIAS + "." + BCcgEOMetadata.ROLLE_EO.ID_ROLLE,
					aIdBenutzerGrp));
		}

		criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_ANLASS_EO.AKTIV, true));
		criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_ANLASS_EO.IST_GEPRUEFT, true));

		if (aAnfrageTyp != null) {
			criteria.add(Restrictions.eq(BCsEOAliases.KULANZ_TYP_ALIAS + "." + BCcgEOMetadata.KULANZ_TYP_EO.PROGRAM_CODE, aAnfrageTyp));
		}

		ProjectionList pl = Projections.projectionList();
		pl.add(Projections.property(BCcgEOMetadata.KULANZ_ANLASS_EO.BEZEICHNUNG), BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_COMBO_OTO.TEXT);
		pl.add(Projections.property(BCcgEOMetadata.KULANZ_ANLASS_EO.ID_KULANZ_ANLASS), BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_COMBO_OTO.ID);

		criteria.setProjection(pl);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdAnfrageAnlassComboOTO.class));
		criteria.addOrder(Order.asc(BCcgEOMetadata.KULANZ_ANLASS_EO.BEZEICHNUNG));

		List<BCiAnfrageAnlassComboOTO> result = this.findAll(criteria);
		return result;

	}

	@Override
	public List<BCcKulanzTypEO> getAnfrageTypEntityList() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzTypEO.class);
		List<BCcKulanzTypEO> result = this.findAll(criteria);
		return result;
	}

@Override
	public Long getAnfrageNumberPostfix(final Integer aJahr) {
	//String queryAsString = "DECLARE @P_NUMMER INT; EXECUTE UP_CALC_KULANZ_NUMMER  @P_NUMMER OUT;";

	StoredProcedureQuery  query = this.currentSession().createStoredProcedureQuery("UP_CALC_KULANZ_NUMMER");
	query.registerStoredProcedureParameter("P_NUMMER",Integer.class, ParameterMode.OUT);
	Object queryResult = query.getOutputParameterValue("P_NUMMER");

	return Long.valueOf((Integer) queryResult);
	}


	@Override
	public Long insertKulanz(final BCcKulanzEO aKulanzEntity) {
		Long idKulanz = (Long) this.getSafeHibernateTemplate().save(aKulanzEntity);

		// flush is necessary because we need to know the change date in the next steps
		this.getSafeHibernateTemplate().flush();

		return idKulanz;
	}

	@Override
	public Long insertKulanzComment(final BCcKulanzBemerkungEO aKulanzBemerkungEntity) {
		Long idKulanzBemerkung = (Long) this.getSafeHibernateTemplate().save(aKulanzBemerkungEntity);
		this.getSafeHibernateTemplate().flush();
		return idKulanzBemerkung;
	}

	@Override
	public Boolean getIsBemerkungZuLesen(final Long aIdKulanz, final Long aIdBenutzerGrp) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzBemerkungEO.class);
		criteria.createAlias(BCcgEOMetadata.KULANZ_BEMERKUNG_EO.KULANZ_BEMERKUNG_FUER, BCsEOAliases.KULANZ_BEMERKUNG_FUER_ALIAS);

		criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_BEMERKUNG_EO.KULANZ + "." + BCcgEOMetadata.KULANZ_EO.ID_KULANZ, aIdKulanz));
		criteria.add(Restrictions.eq(BCsEOAliases.KULANZ_BEMERKUNG_FUER_ALIAS + "." + BCcgEOMetadata.KULANZ_BEMERKUNG_FUER_EO.BENUTZER_GRP + "."
				+ BCcgEOMetadata.ROLLE_EO.ID_ROLLE, aIdBenutzerGrp));
		criteria.add(Restrictions.eq(BCsEOAliases.KULANZ_BEMERKUNG_FUER_ALIAS + "." + BCcgEOMetadata.KULANZ_BEMERKUNG_FUER_EO.IST_GELESEN, false));

		Long count = this.getCount(criteria);

		return count.compareTo(NumberUtils.LONG_ZERO) > 0;
	}

	@Override
	public BCcKulanzNeueBemerkungEO getKulanzNeueBemerkung(final BCcKulanzEO aKulanzEntity, final BCcRolleEO aBenutzerGrpEntity) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzNeueBemerkungEO.class);

		criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_NEUE_BEMERKUNG_EO.KULANZ, aKulanzEntity));
		criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_NEUE_BEMERKUNG_EO.BENUTZER_GRP, aBenutzerGrpEntity));

		BCcKulanzNeueBemerkungEO result = this.findUniqueResult(criteria, false);
		return result;
	}

	@Override
	public void insertKulanzNeueBemerkung(final BCcKulanzNeueBemerkungEO aEntity) {
		this.getSafeHibernateTemplate().save(aEntity);
	}

	@Override
	public void deleteKulanzNeueBemerkung(final BCcKulanzEO aKulanzEntity) {
		String sql = "delete knb from " + BCcgDbMetadata.KULANZ_NEUE_BEMERKUNG_ENTITY.ENTITY_NAME + " knb where "
				+ BCcgDbMetadata.KULANZ_NEUE_BEMERKUNG_ENTITY.ID_KULANZ__NAME + " = " + aKulanzEntity.getIdKulanz().toString()
				+" and not exists (select 1 from "
				+ BCcgDbMetadata.KULANZ_BEMERKUNG_FUER_ENTITY.ENTITY_NAME + " kbf join "
				+ BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.ENTITY_NAME + " kb on kbf."
				+ BCcgDbMetadata.KULANZ_BEMERKUNG_FUER_ENTITY.ID_KULANZ_BEMERKUNG__NAME + " = kb."
				+ BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.ID_KULANZ_BEMERKUNG__NAME + " where kb."
				+ BCcgDbMetadata.KULANZ_BEMERKUNG_ENTITY.ID_KULANZ__NAME + " = " + aKulanzEntity.getIdKulanz().toString()
				+ " and kbf." + BCcgDbMetadata.KULANZ_BEMERKUNG_FUER_ENTITY.ID_BENUTZER_GRP__NAME + " = knb."
				+ BCcgDbMetadata.KULANZ_NEUE_BEMERKUNG_ENTITY.ID_BENUTZER_GRP__NAME + " and kbf."
				+ BCcgDbMetadata.KULANZ_BEMERKUNG_FUER_ENTITY.IST_GELESEN__NAME + " = 0 )";


		this.currentSession().createSQLQuery(sql).executeUpdate();
	}

	@Override
	public BCcKulanzBemerkungEO getKulanzBemerkung(Long aIdKulanzBemerkung) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzBemerkungEO.class);
		criteria.createAlias(BCcgEOMetadata.KULANZ_BEMERKUNG_EO.KULANZ, BCsEOAliases.KULANZ_ALIAS);
		criteria.createAlias(BCcgEOMetadata.KULANZ_BEMERKUNG_EO.DOKUMENT, BCsEOAliases.DOKUMENT_ALIAS, JoinType.LEFT_OUTER_JOIN);
		criteria.add(Restrictions.idEq(aIdKulanzBemerkung));
		BCcKulanzBemerkungEO result = this.findUniqueResult(criteria);
		return result;
	}

	@Override
	public void deleteKulanzBemerkung(BCcKulanzBemerkungEO aKulanzBemerkungEntity) {
		this.getSafeHibernateTemplate().delete(aKulanzBemerkungEntity);
		this.getSafeHibernateTemplate().flush();
	}
	@Override
	public void updateKulanzBemerkung(BCcKulanzBemerkungEO aKulanzBemerkung) {
		this.getSafeHibernateTemplate().saveOrUpdate(aKulanzBemerkung);
		this.getSafeHibernateTemplate().flush();
	}

	@Override
	public void updateKulanz(final BCcKulanzEO aKulanzEntity) {
		this.getSafeHibernateTemplate().saveOrUpdate(aKulanzEntity);

		// flush is necessary because we need to know the change date in the next steps
		this.getSafeHibernateTemplate().flush();
	}

	@Override
	public BCcVBdMeineFahrzeugeEO getMeineFahrzeuge(String aFGN, Long aIdHaendler) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVBdMeineFahrzeugeEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.FGN, aFGN));
		criteria.add(Restrictions.eqOrIsNull(BCcgEOMetadata.V_BD_MEINE_FAHRZEUGE_EO.ID_HAENDLER_ALS_AKTUELL, aIdHaendler));
		BCcVBdMeineFahrzeugeEO vBdMeineFahrzeugeEO = this.findUniqueResult(criteria, false);
		return vBdMeineFahrzeugeEO;
	}

	@Override
	public List<BCcVKulanzBezugEO> getKulanzBezugList(Long aIdKulanz) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcVKulanzBezugEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.V_KULANZ_BEZUG_EO.ID_KULANZ, aIdKulanz));
		List<BCcVKulanzBezugEO> kulanzBezugEOList = this.findAll(criteria);
		return kulanzBezugEOList;
	}

	@Override
	public BCcModellSetEO getModellSetInfo(final String aModellSetName, Integer aJahr,String aNutzungType) {



		DetachedCriteria criteria = DetachedCriteria.forClass(BCcModellSetEO.class,BCsEOAliases.MODELL_SET_ALIAS);
		criteria.add(Restrictions.sqlRestriction(" YEAR({alias}.create_date) = ? ", aJahr, StandardBasicTypes.INTEGER));
		criteria.createAlias(BCsEOAliases.MODELL_SET_ALIAS + "." + BCcgEOMetadata.MODELL_SET_EO.MODELL_SET_GRUPPE, BCsEOAliases.MODELL_SET_GRUPPE_ALIAS);
		criteria.add(Restrictions.sqlRestriction("TRIM({alias}." + BCcgEOMetadata.MODELL_SET_EO.NAME+") = ?", aModellSetName.trim(),StandardBasicTypes.STRING));
		criteria.add(Restrictions.eq(BCsEOAliases.MODELL_SET_GRUPPE_ALIAS + "." +BCcgEOMetadata.MODELL_SET_GRUPPE_EO.NUTZUNG_TYPE, aNutzungType.trim()));

		return findUniqueByCriteria(BCcModellSetEO.class,false,criteria);
	}

	@Override
	public List<BCiAnfrageInfo4ComboOTO> getKulanzList4VfwCombo(Integer aJahr, Long... aIdHaendler) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEO.class);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EO.KULANZ_BEZUG_VFW_SET, BCsEOAliases.KULANZ_BEZUG_VFW_ALIAS);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EO.KULANZ_ANLASS, BCsEOAliases.KULANZ_ANLASS_ALIAS);
		criteria.createAlias(BCsEOAliases.KULANZ_ANLASS_ALIAS + "." + BCcgEOMetadata.KULANZ_ANLASS_EO.KULANZ_TYP, BCsEOAliases.KULANZ_TYP_ALIAS);

		criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_EO.HAENDLER + "." + BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER, aIdHaendler));
		criteria.add(Restrictions.eq(BCsEOAliases.KULANZ_BEZUG_VFW_ALIAS + "." + BCcgEOMetadata.KULANZ_BEZUG_VFW_EO.JAHR, aJahr));
		criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_EO.STATUS, BCnAnfrageStatus.FREIGEGEBEN));
		criteria.add(Restrictions.eq(
				BCsEOAliases.KULANZ_TYP_ALIAS + "." + BCcgEOMetadata.KULANZ_TYP_EO.PROGRAM_CODE,
				BCnAnfrageTypProgramCode.VFW_HALTUNG));

		criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_EO.IST_ANFRAGE, false));

		ProjectionList pl = Projections.projectionList();
		pl.add(
				Projections.distinct(Projections.property(BCcgEOMetadata.KULANZ_EO.ID_KULANZ)),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_INFO4_COMBO_OTO.ID_ANFRAGE);
		pl.add(Projections.property(BCcgEOMetadata.KULANZ_EO.NUMMER), BCcgTOMetadata.ANFRAGE_ANFRAGE_INFO4_COMBO_OTO.NUMMER);
		pl.add(
				Projections.property(BCsEOAliases.KULANZ_ANLASS_ALIAS + "." + BCcgEOMetadata.KULANZ_ANLASS_EO.BEZEICHNUNG),
				BCcgTOMetadata.ANFRAGE_ANFRAGE_INFO4_COMBO_OTO.ANLASS_BEZEICHNUNG);


		criteria.setProjection(pl);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdAnfrageInfo4ComboOTO.class));

		List<BCiAnfrageInfo4ComboOTO> result = this.findAll(criteria);
		return result;
	}

	@Override
	public List<BCiCommonLongAndStringOTO> getModellSetList4VfwCombo(Long aIdAnfrage) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEO.class,BCsEOAliases.KULANZ_ALIAS);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EO.KULANZ_BEZUG_VFW_SET, BCsEOAliases.KULANZ_BEZUG_VFW_ALIAS);
		criteria.createAlias(BCsEOAliases.KULANZ_BEZUG_VFW_ALIAS + "." + BCcgEOMetadata.KULANZ_BEZUG_VFW_EO.MODELL_SET  , BCsEOAliases.MODELL_SET_ALIAS);

		criteria.add(Restrictions.eq(
				BCsEOAliases.KULANZ_ALIAS + "." + BCcgEOMetadata.KULANZ_EO.ID_KULANZ,
				aIdAnfrage));

		ProjectionList pl = Projections.projectionList();
		pl.add(
				Projections.distinct(Projections.property(BCsEOAliases.MODELL_SET_ALIAS + "." + BCcgEOMetadata.MODELL_SET_EO.ID)),
				BCcgTOMetadata.COMMON_COMMON_LONG_AND_STRING_OTO.ID);
		pl.add(
				Projections.property(BCsEOAliases.MODELL_SET_ALIAS + "." + BCcgEOMetadata.MODELL_SET_EO.NAME),
				BCcgTOMetadata.COMMON_COMMON_LONG_AND_STRING_OTO.TEXT);


		criteria.setProjection(pl);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCommonLongAndStringOTO.class));

		List<BCiCommonLongAndStringOTO> result = this.findAll(criteria);
		return result;
	}

	@Override
	public List<BCcKulanzEO> getDifferentAnfrageWithSameBezugPramienAntragOrNull(
			BCiAnfrageBezugPramienAntragCheckTO aPramienAntragItem,
			BCcKulanzEO aKulanzEO) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEO.class);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EO.KULANZ_ANLASS, BCsEOAliases.KULANZ_ANLASS_ALIAS);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EO.HAENDLER, BCsEOAliases.HAENDLER_ALIAS);
		criteria.createAlias(
				BCsEOAliases.KULANZ_ANLASS_ALIAS + "." + BCcgEOMetadata.KULANZ_ANLASS_EO.KULANZ_TYP,
				BCsEOAliases.KULANZ_TYP_ALIAS);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EO.KULANZ_BEZUG_PRAMIEN_ANTRAG_SET, BCsEOAliases.KULANZ_BEZUG_PRAMIENANTRAG_ALIAS);

		criteria.add(Restrictions.eq(
				BCsEOAliases.KULANZ_TYP_ALIAS + "." + BCcgEOMetadata.KULANZ_TYP_EO.PROGRAM_CODE,
				aKulanzEO.getKulanzAnlass().getKulanzTyp().getProgramCode()));
		criteria.add(Restrictions.eq(
				BCsEOAliases.HAENDLER_ALIAS + "." + BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER,
				aKulanzEO.getHaendler().getIdHaendler()));

		if (aKulanzEO.getIdKulanz() == null || aKulanzEO.getIdKulanz() < 0) {
			criteria.add(Restrictions.ne(BCcgEOMetadata.KULANZ_EO.ID_KULANZ, aKulanzEO.getIdKulanz()));
		}

		if (aPramienAntragItem.getIdHandler() != null) {
			criteria.add(Restrictions.eq(
					BCsEOAliases.KULANZ_BEZUG_PRAMIENANTRAG_ALIAS + "." + BCcgEOMetadata.KULANZ_BEZUG_PRAMIENANTRAG_EO.HANDLER + "."
							+ BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER,
					aPramienAntragItem.getIdHandler()));
		}
		else {
			criteria.add(Restrictions.isNull(
					BCsEOAliases.KULANZ_BEZUG_PRAMIENANTRAG_ALIAS + "." + BCcgEOMetadata.KULANZ_BEZUG_PRAMIENANTRAG_EO.HANDLER));
		}

		if (aPramienAntragItem.getFgn() != null) {
			criteria.add(Restrictions.eq(
					BCsEOAliases.KULANZ_BEZUG_PRAMIENANTRAG_ALIAS + "." + BCcgEOMetadata.KULANZ_BEZUG_PRAMIENANTRAG_EO.FGN,
					aPramienAntragItem.getFgn()));
		}
		else {
			criteria.add(Restrictions.isNull(
					BCsEOAliases.KULANZ_BEZUG_PRAMIENANTRAG_ALIAS + "." + BCcgEOMetadata.KULANZ_BEZUG_PRAMIENANTRAG_EO.FGN));
		}

		List<BCcKulanzEO> result = this.findAll(criteria);
		return result;
	}

	@Override
	public List<BCcKulanzEO> getDifferentAnfrageWithSameBezugVfwOrNull(BCiAnfrageBezugVfwCheckTO aVfwItem, BCcKulanzEO aKulanzEO) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEO.class);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EO.KULANZ_ANLASS, BCsEOAliases.KULANZ_ANLASS_ALIAS);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EO.HAENDLER, BCsEOAliases.HAENDLER_ALIAS);
		criteria.createAlias(
				BCsEOAliases.KULANZ_ANLASS_ALIAS + "." + BCcgEOMetadata.KULANZ_ANLASS_EO.KULANZ_TYP,
				BCsEOAliases.KULANZ_TYP_ALIAS);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EO.KULANZ_BEZUG_VFW_SET, BCsEOAliases.KULANZ_BEZUG_VFW_ALIAS);
		criteria.createAlias( BCsEOAliases.KULANZ_BEZUG_VFW_ALIAS + "." + BCcgEOMetadata.KULANZ_BEZUG_VFW_EO.MODELL_SET, BCsEOAliases.MODELL_SET_ALIAS);

		criteria.add(Restrictions.eq(
				BCsEOAliases.KULANZ_TYP_ALIAS + "." + BCcgEOMetadata.KULANZ_TYP_EO.PROGRAM_CODE,
				aKulanzEO.getKulanzAnlass().getKulanzTyp().getProgramCode()));
		criteria.add(Restrictions.eq(
				BCsEOAliases.HAENDLER_ALIAS + "." + BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER,
				aKulanzEO.getHaendler().getIdHaendler()));

		if (aKulanzEO.getIdKulanz() == null || aKulanzEO.getIdKulanz() < 0) {
			criteria.add(Restrictions.ne(BCcgEOMetadata.KULANZ_EO.ID_KULANZ, aKulanzEO.getIdKulanz()));
		}

		if (aVfwItem.getModellSetName() != null) {
			criteria.add(Restrictions.eq(BCsEOAliases.MODELL_SET_ALIAS + "." + BCcgEOMetadata.MODELL_SET_EO.NAME,
					aVfwItem.getModellSetName()));
		}
		else {
			criteria.add(Restrictions.isNull(BCsEOAliases.KULANZ_BEZUG_VFW_ALIAS + "." + BCcgEOMetadata.KULANZ_BEZUG_VFW_EO.MODELL_SET));
		}

		if (aVfwItem.getJahr() != null) {
			criteria.add(Restrictions.eq(
					BCsEOAliases.KULANZ_BEZUG_VFW_ALIAS + "." + BCcgEOMetadata.KULANZ_BEZUG_VFW_EO.JAHR,
					aVfwItem.getJahr()));
		}
		else {
			criteria.add(Restrictions.isNull(BCsEOAliases.KULANZ_BEZUG_VFW_ALIAS + "." + BCcgEOMetadata.KULANZ_BEZUG_VFW_EO.JAHR));
		}

		List<BCcKulanzEO> result = this.findAll(criteria);
		return result;
	}

	@Override
	public List<BCcKulanzEO> getDifferentAnfrageWithSameBezugLwOrNull(BCiAnfrageBezugLwCheckTO aLwItem, BCcKulanzEO aKulanzEO) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEO.class);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EO.KULANZ_ANLASS, BCsEOAliases.KULANZ_ANLASS_ALIAS);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EO.HAENDLER, BCsEOAliases.HAENDLER_ALIAS);
		criteria.createAlias(
				BCsEOAliases.KULANZ_ANLASS_ALIAS + "." + BCcgEOMetadata.KULANZ_ANLASS_EO.KULANZ_TYP,
				BCsEOAliases.KULANZ_TYP_ALIAS);
		criteria.createAlias(BCcgEOMetadata.KULANZ_EO.KULANZ_BEZUG_LW_SET, BCsEOAliases.KULANZ_BEZUG_LW_ALIAS);
		criteria.createAlias( BCsEOAliases.KULANZ_BEZUG_LW_ALIAS+ "." + BCcgEOMetadata.KULANZ_BEZUG_VFW_EO.MODELL_SET,
				BCsEOAliases.MODELL_SET_ALIAS);

		criteria.add(Restrictions.eq(
				BCsEOAliases.KULANZ_TYP_ALIAS + "." + BCcgEOMetadata.KULANZ_TYP_EO.PROGRAM_CODE,
				aKulanzEO.getKulanzAnlass().getKulanzTyp().getProgramCode()));
		criteria.add(Restrictions.eq(
				BCsEOAliases.HAENDLER_ALIAS + "." + BCcgEOMetadata.HAENDLER_EO.ID_HAENDLER,
				aKulanzEO.getHaendler().getIdHaendler()));

		if (aKulanzEO.getIdKulanz() == null || aKulanzEO.getIdKulanz() < 0) {
			criteria.add(Restrictions.ne(BCcgEOMetadata.KULANZ_EO.ID_KULANZ, aKulanzEO.getIdKulanz()));
		}

		if (aLwItem.getModellSetName() != null) {
			criteria.add(Restrictions.eq(BCsEOAliases.MODELL_SET_ALIAS + "." + BCcgEOMetadata.MODELL_SET_EO.NAME,
					aLwItem.getModellSetName()));
		}
		else {
			criteria.add(Restrictions.isNull(BCsEOAliases.MODELL_SET_ALIAS + "." + BCcgEOMetadata.KULANZ_BEZUG_LW_EO.MODELL_SET));
		}

		if (aLwItem.getJahr() != null) {
			criteria.add(Restrictions.eq(BCsEOAliases.KULANZ_BEZUG_LW_ALIAS + "." + BCcgEOMetadata.KULANZ_BEZUG_LW_EO.JAHR, aLwItem.getJahr()));
		}
		else {
			criteria.add(Restrictions.isNull(BCsEOAliases.KULANZ_BEZUG_LW_ALIAS + "." + BCcgEOMetadata.KULANZ_BEZUG_LW_EO.JAHR));
		}

		List<BCcKulanzEO> result = this.findAll(criteria);
		return result;
	}

	@Override
	public BCcModellSetEO getModellSetEO(Long aIdModellSet) {
		return resolveData(BCcModellSetEO.class, aIdModellSet);
	}

}
