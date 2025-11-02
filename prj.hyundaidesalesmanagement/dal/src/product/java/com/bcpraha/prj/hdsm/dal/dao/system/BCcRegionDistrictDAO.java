package com.bcpraha.prj.hdsm.dal.dao.system;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Property;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerVerantwortlichFuerRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.keys.BCcBenutzerVFRegionId;
import com.bcpraha.prj.hdsm.dal.eo.keys.BCcVFDistriktId;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcRegionDistrictDAO}
 * </p>
 * <p>
 * Description: Benutzer region and distrikt Data Access Object implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 15.05 14:46:57
 */
@Repository
public class BCcRegionDistrictDAO extends BCcCommonDAO implements BCiRegionDistrictDAO {

	@Override
	public BCcBenutzerVerantwortlichFuerDistriktEO insertBenutzerDistrikt(BCcBenutzerVerantwortlichFuerDistriktEO aBenutzerDistrikt) {
		aBenutzerDistrikt.setIdVFDistrikt(new BCcVFDistriktId(
				aBenutzerDistrikt.getBenutzer().getIdBenutzer(),
				aBenutzerDistrikt.getDistrikt().getIdDistrikt()));
		BCcBenutzerVerantwortlichFuerDistriktEO benutzerDistriktEO = insertData(aBenutzerDistrikt, true);
		return benutzerDistriktEO;
	}

	@Override
	public BCcBenutzerVerantwortlichFuerRegionEO insertBenutzerRegion(BCcBenutzerVerantwortlichFuerRegionEO aBenutzerRolle) {
		aBenutzerRolle.setIdRegion(new BCcBenutzerVFRegionId(
				aBenutzerRolle.getBenutzer().getIdBenutzer(),
				aBenutzerRolle.getRegion().getIdRegion()));
		BCcBenutzerVerantwortlichFuerRegionEO benutzerVFRegionEO = insertData(aBenutzerRolle, true);
		return benutzerVFRegionEO;
	}

	@Override
	public void deleteBenutzerDistrikt(BCcBenutzerVerantwortlichFuerDistriktEO aBenutzerDistrikt) {
		deleteData(aBenutzerDistrikt);
	}

	@Override
	public void deleteBenutzerRegion(BCcBenutzerVerantwortlichFuerRegionEO aBenutzerRegion) {
		deleteData(aBenutzerRegion);
	}

	@Override
	public List<BCcBenutzerVerantwortlichFuerDistriktEO> findAllBenutzerDistrikt(Long aIdBenutzer) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcBenutzerVerantwortlichFuerDistriktEO.class, "uds");
		criteria.createAlias(resolvePropertyName("uds", BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_EO.BENUTZER), "u");
		criteria.add(Restrictions.isNotNull(BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_EO.BENUTZER));
		criteria.add(Restrictions.eq(resolvePropertyName("u", BCcgEOMetadata.BENUTZER_EO.ID_BENUTZER), aIdBenutzer));

		return findAll(criteria);
	}

	@Override
	public List<BCcBenutzerVerantwortlichFuerRegionEO> findAllBenutzerRegion(Long aIdBenutzer) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcBenutzerVerantwortlichFuerRegionEO.class, "us");
		criteria.createAlias(resolvePropertyName("us", BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_EO.BENUTZER), "u");

		criteria.add(Restrictions.eq(resolvePropertyName("u", BCcgEOMetadata.BENUTZER_EO.ID_BENUTZER), aIdBenutzer));

		List<BCcBenutzerVerantwortlichFuerRegionEO> userRegions = findAll(criteria);
		return userRegions;
	}


	@Override
	public List<BCcRegionEO> getAvailableRegionList(Long... aExcludedRegionIds) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcRegionEO.class, "r");

		if (aExcludedRegionIds != null && aExcludedRegionIds.length > 0) {
			criteria.add(Restrictions.not(Restrictions.in(
					resolvePropertyName("r", BCcgEOMetadata.REGION_EO.ID_REGION),
					(Object[]) aExcludedRegionIds)));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("r", BCcgEOMetadata.REGION_EO.ID_REGION)));

		List<BCcRegionEO> regionList = findAll(criteria);
		return regionList;
	}

	@Override
	public List<BCcRegionEO> getAvailableRegionListByBenutzer(Long aIdBenutzer) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcRegionEO.class, "r");

		criteria.addOrder(Order.asc(resolvePropertyName("r", BCcgEOMetadata.REGION_EO.ID_REGION)));

		DetachedCriteria subCriteriaEqual = DetachedCriteria.forClass(BCcBenutzerVerantwortlichFuerRegionEO.class, "bvfrin");
		subCriteriaEqual.add(Restrictions.eq(BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_EO.ID_BENUTZER_V_F_REGION__ID_BENUTZER, aIdBenutzer));
		subCriteriaEqual.setProjection(Projections.property(BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_EO.ID_REGION));

		DetachedCriteria subCriteriaNotEqual = DetachedCriteria.forClass(BCcBenutzerVerantwortlichFuerRegionEO.class, "bvfrinnotin");
		subCriteriaNotEqual.add(Restrictions.ne(BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_EO.ID_BENUTZER_V_F_REGION__ID_BENUTZER, aIdBenutzer));
		subCriteriaNotEqual.setProjection(Projections.property(BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_REGION_EO.ID_REGION));

		criteria.add(
				Restrictions.or(
						Property.forName(resolvePropertyName("r", BCcgEOMetadata.REGION_EO.ID_REGION)).in(subCriteriaEqual),
						Property.forName(resolvePropertyName("r", BCcgEOMetadata.REGION_EO.ID_REGION)).notIn(subCriteriaNotEqual))
		);

		return findAll(criteria);
	}

	@Override
	public List<BCcDistriktEO> getAvailableDistriktList(Long... aExcludedDistrictIds) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDistriktEO.class, "d");

		if (aExcludedDistrictIds != null && aExcludedDistrictIds.length > 0) {
			criteria.add(Restrictions.not(Restrictions.in(
					resolvePropertyName("d", BCcgEOMetadata.DISTRIKT_EO.ID_DISTRIKT),
					(Object[]) aExcludedDistrictIds)));
		}

		criteria.addOrder(Order.asc(resolvePropertyName("d", BCcgEOMetadata.DISTRIKT_EO.ID_DISTRIKT)));

		List<BCcDistriktEO> districtList = findAll(criteria);
		return districtList;
	}

	@Override
	public List<BCcDistriktEO> getAvailableDistriktListByBenutzer(Long aIdBenutzer) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDistriktEO.class, "d");

		criteria.addOrder(Order.asc(resolvePropertyName("d", BCcgEOMetadata.DISTRIKT_EO.ID_DISTRIKT)));

		DetachedCriteria subCriteriaEqual = DetachedCriteria.forClass(BCcBenutzerVerantwortlichFuerDistriktEO.class, "bvfdin");
		subCriteriaEqual.add(Restrictions.eq(BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_EO.ID_V_F_DISTRIKT__ID_BENUTZER, aIdBenutzer));
		subCriteriaEqual.setProjection(Projections.property(BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_EO.ID_V_F_DISTRIKT__ID_DISTRIKT));

		DetachedCriteria subCriteriaNotEqual = DetachedCriteria.forClass(BCcBenutzerVerantwortlichFuerDistriktEO.class, "bvfdinnotin");
		subCriteriaNotEqual.add(Restrictions.ne(BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_EO.ID_V_F_DISTRIKT__ID_BENUTZER, aIdBenutzer));
		subCriteriaNotEqual.setProjection(Projections.property(BCcgEOMetadata.BENUTZER_VERANTWORTLICH_FUER_DISTRIKT_EO.ID_V_F_DISTRIKT__ID_DISTRIKT));

		criteria.add(
				Restrictions.or(
						Property.forName(resolvePropertyName("d", BCcgEOMetadata.DISTRIKT_EO.ID_DISTRIKT)).in(subCriteriaEqual),
						Property.forName(resolvePropertyName("d", BCcgEOMetadata.DISTRIKT_EO.ID_DISTRIKT)).notIn(subCriteriaNotEqual))
		);

		return findAll(criteria);
	}

	@Override
	public BCcDistriktEO getDistrikt(Long aIdDistrikt)
	{
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcDistriktEO.class, "d");

		criteria.add(Restrictions.eq(BCcgEOMetadata.DISTRIKT_EO.ID_DISTRIKT, aIdDistrikt));

		return findUniqueResult(criteria, false);
	}
}
