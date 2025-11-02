package com.bcpraha.prj.hdsm.dal.dao.benutzer;
import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;
import java.util.Arrays;
import java.util.List;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import org.hibernate.criterion.*;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnSsoBenutzerRolle;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdBenutzerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoBenutzerSsoRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.keys.BCcBenutzerRolleId;
import com.bcpraha.prj.hdsm.dal.eo.keys.BCcSsoBenutzerRolleId;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcBenutzerDAO}
 * </p>
 * <p>
 * Description: Benutzer Data Access Object implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 15.05 13:58:00
 */
@Repository
public class BCcBenutzerDAO extends BCcCommonDAO implements BCiBenutzerDAO {

	@Override
	public BCcBenutzerEO getBenutzer(Long aIdBenutzer) {
		BCcBenutzerEO userEO = resolveData(BCcBenutzerEO.class, aIdBenutzer);
		return userEO;
	}

	@Override
	public BCcBenutzerEO findBenutzer(String aLoginName, boolean aCaseInsensitive) {
		Criterion loginNameCriterion;

		if (aCaseInsensitive) {
			loginNameCriterion = Restrictions.ilike(BCcgEOMetadata.BENUTZER_EO.LOGIN_NAME, aLoginName, MatchMode.EXACT);
		} else {
			loginNameCriterion = Restrictions.eq(BCcgEOMetadata.BENUTZER_EO.LOGIN_NAME, aLoginName);
		}

		BCcBenutzerEO userEO = findUniqueByCriteria(BCcBenutzerEO.class, false, loginNameCriterion);

		return userEO;
	}

	@Override
	public BCcBenutzerEO insertBenutzer(BCcBenutzerEO aBCcBenutzerEO) {
		BCcBenutzerEO benutzerEO = insertData(aBCcBenutzerEO, true);
		return benutzerEO;
	}

	@Override
	public List<BCiBenutzerBrowseViewItemOTO> getBenutzerItemList(BCiDataFilterITO<?> aDataFilter) {

		BCcBenutzerForGridCriteriaBuilder criteriaBuilder = createUserForGridCriteriaBuilder();

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdBenutzerBrowseViewItemOTO.class));
		List<BCiBenutzerBrowseViewItemOTO> list = findByCriteria(criteria, aDataFilter);
		list.forEach(benutzer -> {
			if ((benutzer.getHaendlerAktiv() == null)) {
				((BCcgdBenutzerBrowseViewItemOTO) benutzer).setHaendlerAktiv(false);
			}
		});

		return list;
	}

	@Override
	public Long getBenutzerItemCount(BCiDataFilterITO<?> aDataFilter) {

		BCcBenutzerForGridCriteriaBuilder criteriaBuilder = createUserForGridCriteriaBuilder();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		Long count = this.getCount(criteria);
		return count;
	}

	@Override
	public BCcRolleEO getBenutzerRolleDefinition(BCnBenutzerRolle aBenutzerRolle) {
		BCcRolleEO userRoleDefinitionEO = findUniqueByCriteria(
				BCcRolleEO.class,
				true,
				Restrictions.eq(BCcgEOMetadata.BENUTZER_ROLLE_EO.BENUTZER_ROLLE, aBenutzerRolle));

		return userRoleDefinitionEO;
	}

	@Override
	public List<BCcRolleEO> getBenutzerRolleDefinition() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcRolleEO.class);
		criteria.addOrder(Order.asc(BCcgEOMetadata.BENUTZER_ROLLE_EO.BENUTZER_ROLLE));

		List<BCcRolleEO> userRoleDefinitionList = findAll(criteria);

		return userRoleDefinitionList;
	}

	@Override
	public List<BCiCommonLongAndStringOTO> getBenutzerRolleList4Combo(BCnBenutzerRolle[] aBenutzerRoleCodes) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcRolleEO.class);
		if (aBenutzerRoleCodes != null)
			criteria.add(Restrictions.in(BCcgEOMetadata.ROLLE_EO.BENUTZER_ROLLE, Arrays.asList(aBenutzerRoleCodes)));

		ProjectionList projectionList = resolveProjectionCommonLongAndString();

		criteria.setProjection(projectionList);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCommonLongAndStringOTO.class));

		criteria.addOrder(Order.asc(BCcgEOMetadata.ROLLE_EO.BENUTZER_ROLLE));

		List<BCiCommonLongAndStringOTO> result = findAll(criteria);

		return result;
	}

	private ProjectionList resolveProjectionCommonLongAndString() {
		ProjectionList projectionList = Projections.projectionList();
		projectionList.add(
				Projections.property(BCcgEOMetadata.ROLLE_EO.BEZEICHNUNG),
				BCcgTOMetadata.COMMON_COMMON_LONG_AND_STRING_OTO.TEXT);
		projectionList.add(
				Projections.property(BCcgEOMetadata.ROLLE_EO.ID_ROLLE),
				BCcgTOMetadata.COMMON_COMMON_LONG_AND_STRING_OTO.ID);

		return projectionList;
	}

	/////////////////////////////////////////////////////////////////////////////
	// SSO Benutzer
	/////////////////////////////////////////////////////////////////////////////

	@Override
	public BCcSsoBenutzerEO getSsoBenutzer(Long aSsoBenutzerId) {
		BCcSsoBenutzerEO ssoBenutzer = resolveData(BCcSsoBenutzerEO.class, aSsoBenutzerId);
		return ssoBenutzer;
	}

	@Override
	public BCcSsoBenutzerEO findSsoBenutzer(String aSsoBenutzerUniqueId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSsoBenutzerEO.class, "b");
		criteria.add(Restrictions.eq(resolvePropertyName("b", BCcgEOMetadata.SSO_BENUTZER_EO.SSO_USER_NAME), aSsoBenutzerUniqueId));
		return findUniqueByCriteria(BCcSsoBenutzerEO.class, false, criteria);
	}

	@Override
	public BCcSsoBenutzerEO getExternalSsoBenutzerForBenutzer(Long aIdBenutzer) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSsoBenutzerEO.class, "esu");
		criteria.createAlias(resolvePropertyName("esu", BCcgEOMetadata.SSO_BENUTZER_EO.BENUTZER), "u");

		criteria.add(Restrictions.eq(resolvePropertyName("u", BCcgEOMetadata.BENUTZER_EO.ID_BENUTZER), aIdBenutzer));
		// TODO workaround for juraj
		List<BCcSsoBenutzerEO> externalUser = findAll(criteria);
		return externalUser.size() > 0 ? externalUser.get(0) : new BCcSsoBenutzerEO();
	}

	@Override
	public BCcSsoBenutzerEO insertSsoBenutzer(BCcSsoBenutzerEO aSsoBenutzerEO) {
		BCcSsoBenutzerEO ssoBenutzerEO = insertData(aSsoBenutzerEO, true);
		return ssoBenutzerEO;
	}

	@Override
	public BCcSsoRolleEO getSsoRolle(BCnSsoBenutzerRolle aSsoBenutzerRolle) {
		BCcSsoRolleEO ssoRolleEO = findUniqueByCriteria(
				BCcSsoRolleEO.class,
				false,
				Restrictions.eq(BCcgEOMetadata.SSO_BENUTZER_SSO_ROLLE_EO.SSO_BENUTZER_ROLLE, aSsoBenutzerRolle));
		return ssoRolleEO;
	}

	@Override
	public List<BCcSsoRolleEO> getSsoRollenForSsoBenutzer(Long aSsoBenutzerId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSsoRolleEO.class, "sr");

		// BCcSsoRolleEO->BCcSsoBenutzerSsoRolleEO->BCcSsoBenutzerEO == aSsoBenutzerId
		criteria.createAlias(resolvePropertyName("sr", BCcgEOMetadata.SSO_ROLLE_EO.SSO_BENUTZER), "sb");
		criteria.createAlias(resolvePropertyName("sb", BCcgEOMetadata.SSO_BENUTZER_SSO_ROLLE_EO.SSO_BENUTZER), "sbeo");
		criteria.add(Restrictions.eq(resolvePropertyName("sbeo", BCcgEOMetadata.SSO_BENUTZER_EO.ID_SSO_BENUTZER_NAME), aSsoBenutzerId));

		return findAll(criteria);
	}

	@Override
	public BCcSsoRolleEO getSsoRolle(Long aSsoBenutzerIdRolle) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSsoRolleEO.class, "r");
		criteria.add(Restrictions.eq(resolvePropertyName("r", BCcgEOMetadata.SSO_ROLLE_EO.SSO_ID), aSsoBenutzerIdRolle));

		return findUniqueByCriteria(BCcSsoRolleEO.class, false, criteria);
	}

	@Override
	public BCcSsoRolleEO insertSsoRolle(BCcSsoRolleEO aSsoRolleEO) {
		BCcSsoRolleEO ssoRolle = insertData(aSsoRolleEO, true);
		return ssoRolle;
	}

	@Override
	public BCcBenutzerRolleEO findBenutzerRolle(Long aIdBenutzer, Long aMandantId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcBenutzerRolleEO.class, "ur");
		criteria.createAlias(resolvePropertyName("ur", BCcgEOMetadata.BENUTZER_ROLLE_EO.BENUTZER), "u");

		criteria.add(Restrictions.eq(resolvePropertyName("u", BCcgEOMetadata.BENUTZER_EO.ID_BENUTZER), aIdBenutzer));

		BCcBenutzerRolleEO userRoleEO = findUniqueByCriteria(BCcBenutzerRolleEO.class, false, criteria);

		return userRoleEO;
	}

	@Override
	public BCcBenutzerRolleEO insertBenutzerRolle(BCcBenutzerRolleEO aBenutzerRolle) {
		aBenutzerRolle.setBenutzerRolleId(new BCcBenutzerRolleId(
				aBenutzerRolle.getBenutzer().getIdBenutzer(),
				aBenutzerRolle.getBenutzerRolle().getIdRolle()));
		BCcBenutzerRolleEO benutzerRolleEO = insertData(aBenutzerRolle, true);
		benutzerRolleEO.getBenutzer().getBenutzerRolleCollection().add(benutzerRolleEO);
		return benutzerRolleEO;
	}

	@Override
	public BCcRolleEO getBenutzerRolle(BCnBenutzerRolle aBenutzerRolle) {
		BCcRolleEO ssoRolleEO = findUniqueByCriteria(
				BCcRolleEO.class,
				true,
				Restrictions.eq(BCcgEOMetadata.BENUTZER_ROLLE_EO.BENUTZER_ROLLE, aBenutzerRolle));
		return ssoRolleEO;
	}

	@Override
	public void deleteSsoBenutzerRolle(BCcSsoBenutzerSsoRolleEO aSsoBenutzerRolle) {
		aSsoBenutzerRolle.getSsoBenutzer().getSsoBenutzerRolleCollection().remove(aSsoBenutzerRolle);
		aSsoBenutzerRolle.getSsoBenutzerRolle().getSsoBenutzer().remove(aSsoBenutzerRolle);
		deleteData(aSsoBenutzerRolle);
	}

	@Override
	public BCcSsoBenutzerSsoRolleEO insertSsoBenutzerRolle(BCcSsoBenutzerSsoRolleEO aSsoBenutzerRolleEO) {
		aSsoBenutzerRolleEO.setIdSsoBenutzerRolle(new BCcSsoBenutzerRolleId(
				aSsoBenutzerRolleEO.getSsoBenutzer().getIdSsoBenutzerName(),
				aSsoBenutzerRolleEO.getSsoBenutzerRolle().getIdSsoRolle()));
		BCcSsoBenutzerSsoRolleEO benutzerRoleEO = insertData(aSsoBenutzerRolleEO, true);
		benutzerRoleEO.getSsoBenutzer().getSsoBenutzerRolleCollection().add(benutzerRoleEO);
		return benutzerRoleEO;
	}

	@Override
	public BCcSsoBenutzerSsoRolleEO getSsoBenutzerRolle(BCcSsoRolleEO aSsoRolleEO, BCcSsoBenutzerEO aSsoBenutzer) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSsoBenutzerSsoRolleEO.class, "sbr");
		criteria.add(Restrictions.eq(resolvePropertyName("sbr", BCcgEOMetadata.SSO_BENUTZER_SSO_ROLLE_EO.SSO_BENUTZER_ROLLE), aSsoRolleEO));
		criteria.add(Restrictions.eq(resolvePropertyName("sbr", BCcgEOMetadata.SSO_BENUTZER_SSO_ROLLE_EO.SSO_BENUTZER), aSsoBenutzer));
		return findUniqueByCriteria(BCcSsoBenutzerSsoRolleEO.class, true, criteria);
	}

	@Override
	public void deleteBenutzerRolle(BCcBenutzerRolleEO aUserRoleEO) {
		BCcBenutzerEO userEO = aUserRoleEO.getBenutzer();
		userEO.getBenutzerRolleCollection().remove(aUserRoleEO);

		deleteData(aUserRoleEO);
	}

	/////////////////////////////////////////////////////////////////////////////
	// Internal routines
	/////////////////////////////////////////////////////////////////////////////

	private BCcBenutzerForGridCriteriaBuilder createUserForGridCriteriaBuilder() {
		return new BCcBenutzerForGridCriteriaBuilder();
	}

	@Override
	public List<String> getRegionalleiterEmailList(Long aIdRegion) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSsoBenutzerEO.class, "sb");
		criteria.createAlias(resolvePropertyName("sb", BCcgEOMetadata.SSO_BENUTZER_EO.BENUTZER), "b");
		criteria.createAlias(resolvePropertyName("b", BCcgEOMetadata.BENUTZER_EO.BENUTZER_VERANTWORTLICH_FUER_REGION_COLLECTION), "br");
		criteria.createAlias(resolvePropertyName("b", BCcgEOMetadata.BENUTZER_EO.BENUTZER_ROLLE_COLLECTION), "brr");
		criteria.createAlias(resolvePropertyName("brr", BCcgEOMetadata.BENUTZER_ROLLE_EO.BENUTZER_ROLLE), "r");


		// where id region
		criteria.add(Restrictions.eq(resolvePropertyName("br", BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_EO.ID_REGION), aIdRegion));
		// where benutzer role
		criteria.add(Restrictions.eq(resolvePropertyName("r", BCcgEOMetadata.ROLLE_EO.BENUTZER_ROLLE), BCnBenutzerRolle.REGION_DIRECTOR));
		// select
		criteria.setProjection(Projections.property(BCcgEOMetadata.SSO_BENUTZER_EO.EMAIL));

		return findAll(criteria);
	}

	@Override
	public List<String> getDistriktleiterEmailList(Long aIdDistrikt) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSsoBenutzerEO.class, "sb");
		criteria.createAlias(resolvePropertyName("sb", BCcgEOMetadata.SSO_BENUTZER_EO.BENUTZER), "b");
		criteria.createAlias(resolvePropertyName("b", BCcgEOMetadata.BENUTZER_EO.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_COLLECTION), "bd");
		criteria.createAlias(resolvePropertyName("b", BCcgEOMetadata.BENUTZER_EO.BENUTZER_ROLLE_COLLECTION), "brr");
		criteria.createAlias(resolvePropertyName("brr", BCcgEOMetadata.BENUTZER_ROLLE_EO.BENUTZER_ROLLE), "r");


		// where id region
		criteria.add(Restrictions.eq(resolvePropertyName("bd", BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_EO.ID_DISTRIKT), aIdDistrikt));
		// where benutzer role
		criteria.add(Restrictions.eq(resolvePropertyName("r", BCcgEOMetadata.ROLLE_EO.BENUTZER_ROLLE), BCnBenutzerRolle.DISTRICT_DIRECTOR));
		// select
		criteria.setProjection(Projections.property(BCcgEOMetadata.SSO_BENUTZER_EO.EMAIL));

		return findAll(criteria);
	}

	@Override
	public List<BCiCommonLongAndStringOTO> getListOfWorkflowBenutzerGrpIdAndName() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcRolleEO.class);
		ProjectionList projectionList = resolveProjectionCommonLongAndString();
		criteria.setProjection(projectionList);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCommonLongAndStringOTO.class));

		criteria.addOrder(Order.asc(BCcgEOMetadata.ROLLE_EO.BEZEICHNUNG));

		List<BCiCommonLongAndStringOTO> result = findAll(criteria);

		return result;
	}
	@Override
	public List<BCiCommonLongAndStringOTO> getBenutzerGrpList4Combo(List<BCnBenutzerRolle> aBenutzerRolleList) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcRolleEO.class);

		criteria.add(Restrictions.in(BCcgEOMetadata.ROLLE_EO.BENUTZER_ROLLE, aBenutzerRolleList));

		ProjectionList projectionList = resolveProjectionCommonLongAndString();

		criteria.setProjection(projectionList);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdCommonLongAndStringOTO.class));

		criteria.addOrder(Order.asc(BCcgEOMetadata.ROLLE_EO.BEZEICHNUNG));

		List<BCiCommonLongAndStringOTO> result = findAll(criteria);

		return result;
	}


	@Override
	public BCcRolleEO getBenutzerGrp(Long aIdBenutzerGrp) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcRolleEO.class);
		criteria.add(Restrictions.idEq(aIdBenutzerGrp));

		BCcRolleEO result = this.findUniqueResult(criteria);
		return result;
	}

	@Override
	public BCcRolleEO getBenutzerGrp(BCnBenutzerRolle aRolle) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcRolleEO.class);

		criteria.add(Restrictions.eq(BCcgEOMetadata.ROLLE_EO.BENUTZER_ROLLE, aRolle));

		BCcRolleEO result = this.findUniqueResult(criteria);
		return result;
	}


}
