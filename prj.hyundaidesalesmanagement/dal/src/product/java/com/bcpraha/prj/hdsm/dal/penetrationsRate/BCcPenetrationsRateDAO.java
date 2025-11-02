package com.bcpraha.prj.hdsm.dal.penetrationsRate;

import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.resolveColumnValue;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.apache.commons.lang3.time.DateUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;
import org.springframework.util.CollectionUtils;

import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.penetrationsRate.BCnPenetrationsRateNodeTyp;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCcgdPenetrationsRateFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCcgdPenetrationsRateItemOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateItemOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCigdPenetrationsRateItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.penetrationsRate.BCcPenetrationFahrzeugEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcPenetrationsRateDAO}
 * </p>
 * <p>
 * Description: BCcPenetrationsRateDAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 22.06.2023 9:46
 */
@Repository
public class BCcPenetrationsRateDAO extends BCcCommonDAO implements BCiPenetrationsRateDAO {

	/**
	 * Checks if the value is null and if not converts it to Long. Returns null otherwise.
	 *
	 * @param aVal Object value
	 * @return Long with value or null
	 */
	public static Long intToLongWithCheck(Object aVal) {
		if (aVal == null)
			return null;
		return Long.valueOf(resolveColumnValue(aVal, Integer.class));
	}

	private BCcPenetrationsRateFahrzeugeForGridCriteriaBuilder createGridCriteriaBuilderForFahrzeuge() {
		return new BCcPenetrationsRateFahrzeugeForGridCriteriaBuilder();
	}

	/**
	 * @param aDataFilter grid filter
	 * @param aFilterObj Set of information determining certain rows from the fahrzeuge browse (identity info and logical info).
	 * 		The information are grouped in the main grid and in the portlet as a sensitive link.
	 * @param aForExport the result set will contain all nodes (some might be in children[] otherwise)
	 * @return list of items
	 */
	@Override
	public List<BCiPenetrationsRateFahrzeugeBrowseViewItemOTO> getFahrzeugeItemList(
			BCiDataFilterITO<?> aDataFilter,
			BCiPenetrationsRateFahrzeugeFilterITO aFilterObj,
			boolean aForExport) {

		var criteriaBuilder = createGridCriteriaBuilderForFahrzeuge();

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdPenetrationsRateFahrzeugeBrowseViewItemOTO.class));
		createFilters(criteria, aFilterObj);

		List<BCiPenetrationsRateFahrzeugeBrowseViewItemOTO> list;

		if (!aForExport)
			list = findByCriteria(criteria, aDataFilter);
		else
			list = findAll(criteria);
		return list;
	}

	private void setStatusDatumRestriction(DetachedCriteria aCriteria, Date aStatusDatum) {
		var pureDate = DateUtils.truncate(aStatusDatum, Calendar.DAY_OF_MONTH);
		aCriteria.add(Restrictions.eq(BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.STATUS_DATUM, pureDate));
	}

	private void createFilters(DetachedCriteria aCriteria, BCiPenetrationsRateFahrzeugeFilterITO aFilterObj) {
		setStatusDatumRestriction(aCriteria, aFilterObj.getStatusDatum());

		if (aFilterObj.getIdDistrikt() != null)
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.ID_DISTRIKT, aFilterObj.getIdDistrikt()));

		if (aFilterObj.getIdRegion() != null)
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.ID_REGION, aFilterObj.getIdRegion()));

		if (aFilterObj.getIdHaendler() != null)
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.ID_HAUPT_HAENDLER, aFilterObj.getIdHaendler()));

		var critFinance = Restrictions.like(BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.BANK_NAME, "Fin", MatchMode.ANYWHERE);
		var critLeasing = Restrictions.like(BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.BANK_NAME, "Lea", MatchMode.ANYWHERE);
		var critAndere = Restrictions.eqOrIsNull(BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.BANK_NAME, "");

		switch (aFilterObj.getColumnType()) {
		case FINANCE:
			aCriteria.add(critFinance);
			break;
		case GESAMT:
			aCriteria.add(Restrictions.or(critFinance, critLeasing, critAndere));
			break;
		case LEASING:
			aCriteria.add(critLeasing);
			break;
		case ANDERE:
			aCriteria.add(critAndere);
			break;
		default:
			throw BCsExceptionFactory.illegalArgumentException("Invalid argument.", null);
		}
	}

	/**
	 * @param aDataFilter grid filter
	 * @param aFilterObj Set of information determining certain rows from the fahrzeuge browse (identity info and logical info).
	 * 		The information are grouped in the main grid and in the portlet as a sensitive link.
	 * @return count of records
	 */
	@Override
	public Long getFahrzeugeItemCount(BCiDataFilterITO<?> aDataFilter, BCiPenetrationsRateFahrzeugeFilterITO aFilterObj) {
		var criteriaBuilder = createGridCriteriaBuilderForFahrzeuge();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		createFilters(criteria, aFilterObj);

		return this.getCount(criteria);
	}

	/**
	 * getPenetrationsRateMinDate
	 *
	 * @return possible values for combobox status datum
	 */
	@Override
	public List<Date> getPossibleValuesForStatusDatum() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcPenetrationFahrzeugEO.class);
		criteria.setProjection(Projections.distinct(Projections.property(BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.STATUS_DATUM)));
		criteria.addOrder(Order.desc(BCcgEOMetadata.PENETRATION_FAHRZEUG_EO.STATUS_DATUM));
		return findAll(criteria);
	}

	private BCcgdPenetrationsRateItemOTO initRootNode() {
		var root = new BCcgdPenetrationsRateItemOTO();

		initNode(root);
		root.setIdItem(-1L);
		root.setName(BCsLocalizator.getText(BCrgHDSMBundle.HANDLERNETZ_GESAMT));
		root.setNodeTyp(BCnPenetrationsRateNodeTyp.GESAMT);
		root.setLeaf(false);
		root.setExpanded(true);

		//other attributes will be set in calculation process

		return root;
	}

	public BCiPenetrationsRateItemOTO getPortletData(
			Date aStatusDatum,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt) {
		String queryAsString =
				"EXEC UP_GET_PENETRATIONSRATE_DATA :idRegion, :idDistrikt, :idHaendler, :statusDatum, :isSum";

		Query query = this.currentSession().createSQLQuery(queryAsString);
		query.setParameter("idRegion", aIdRegion);
		query.setParameter("idDistrikt", aIdDistrikt);
		query.setParameter("idHaendler", aIdHaendler);
		query.setParameter("statusDatum", aStatusDatum);
		query.setParameter("isSum", 1);
		List<Object> obj = query.list();
		BCcgdPenetrationsRateItemOTO oto = initRootNode();
		initNode(oto);
		if (CollectionUtils.isEmpty(obj))
			return oto;
		var row = (Object[]) obj.get(0);
		//cannot be null - when its null, it means the result set is empty
		if (intToLongWithCheck(row[0]) == null)
			return oto;

		int colIndex = 0;
		oto.setFinanceCount(intToLongWithCheck(row[colIndex++]));
		oto.setLeasingCount(intToLongWithCheck(row[colIndex++]));
		oto.setAndereCount(intToLongWithCheck(row[colIndex++]));

		calcOtherAttributesAfterSum(oto, false);

		return oto;
	}

	private void processHaendlerRecord(
			BCcgdPenetrationsRateItemOTO aOto,
			Object[] aObj, List<BCiPenetrationsRateItemOTO> aRegionList,
			Map<Long, BCigdPenetrationsRateItemOTO> aDistriktMap,
			boolean aIsFlat,
			List<BCiPenetrationsRateItemOTO> aResultSet,
			boolean aIsHaendler
	) {
		int colIndex = 0;
		initNode(aOto);
		aOto.setNodeTyp(BCnPenetrationsRateNodeTyp.HAENDLER);
		aOto.setLeaf(true);
		aOto.setExpanded(false);
		aOto.setChildren(new ArrayList<>()); //haendler has no children

		// id of item is also id of haendler (on the zero index)
		aOto.setIdItem(Long.valueOf(resolveColumnValue(aObj[colIndex], Integer.class)));
		aOto.setIdHaendler(intToLongWithCheck(aObj[colIndex++]));
		aOto.setIdDistrikt(intToLongWithCheck(aObj[colIndex++]));
		aOto.setIdRegion(intToLongWithCheck(aObj[colIndex++]));
		//haendler name
		String hdlString = BCsLocalizator.getText(BCrgHDSMBundle.HDL);
		String hdlName = resolveColumnValue(aObj[colIndex++], String.class);
		String hdlNummer = resolveColumnValue(aObj[colIndex++], String.class);
		aOto.setName(hdlString + " " + hdlNummer + " " + hdlName);

		String districtName, regionName;
		districtName = BCsLocalizator.getText(BCrgHDSMBundle.DISTRIKT) + " "
				+ resolveColumnValue(aObj[colIndex++], String.class);
		regionName = BCsLocalizator.getText(BCrgHDSMBundle.REGION) + " " + resolveColumnValue(
				aObj[colIndex++],
				String.class);

		aOto.setFinanceCount(intToLongWithCheck(aObj[colIndex++]));
		aOto.setLeasingCount(intToLongWithCheck(aObj[colIndex++]));
		aOto.setAndereCount(intToLongWithCheck(aObj[colIndex++]));

		//is possible it will be added one day
//
//		aOto.setIstHdlzulKfzNichtAktiv(intToLongWithCheck(aObj[colIndex++]));
//		aOto.setIstKunzulKfzNichtAktiv(intToLongWithCheck(aObj[colIndex++]));
//		aOto.setIstKunzulAppNichtAktiv(intToLongWithCheck(aObj[colIndex++]));

		calcOtherAttributesAfterSum(aOto, aIsFlat);

		if (!aIsHaendler)
			addToParentDistrikt(aRegionList, aDistriktMap, aOto, districtName, regionName, aIsFlat, aResultSet);

		//if it's for export
		if (aIsFlat || aIsHaendler)
			aResultSet.add(aOto);

	}

	/**
	 * getPenetrationsRateData
	 *
	 * @param aDate status datum
	 * @param aIdHaendler idHaendler
	 * @param aIdRegion idRegion
	 * @param aIdDistrikt idDistrikt
	 * @param aIsFlat the result set will contain all nodes (some might be in children[] otherwise)
	 * @return rows of main grid
	 */
	@Override
	public List<BCiPenetrationsRateItemOTO> getData(
			Date aDate,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt,
			boolean aIsFlat) {
		List<BCiPenetrationsRateItemOTO> resultSet = new ArrayList<>();

		String queryAsString =
				"EXEC UP_GET_PENETRATIONSRATE_DATA :idRegion, :idDistrikt, :idHaendler, :statusDatum, :isSum";

		Query query = this.currentSession().createSQLQuery(queryAsString);
		query.setParameter("idRegion", aIdRegion);
		query.setParameter("idDistrikt", aIdDistrikt);
		query.setParameter("idHaendler", aIdHaendler);
		query.setParameter("statusDatum", aDate);
		query.setParameter("isSum", 0);
		List result = query.list();

		boolean isHaendler = aIdHaendler != null;

		// add to its parent and also to the root
		// the root (gesamt) is the first record in the result list
		BCcgdPenetrationsRateItemOTO root = initRootNode();
		if (!isHaendler)
			resultSet.add(root);

		var distriktMap = new HashMap<Long, BCigdPenetrationsRateItemOTO>(); //ID -> distrikt
		var regionList = root.getChildren(); //ID -> distrikt

		for (Object aO : result) {
			BCcgdPenetrationsRateItemOTO oto = new BCcgdPenetrationsRateItemOTO();
			var obj = (Object[]) aO;
			if (obj[0] == null) // when id of item is null then the result set is empty
				return resultSet;
			processHaendlerRecord(oto, obj, regionList, distriktMap, aIsFlat, resultSet, isHaendler);
		}
		//haendler is not allowed to see gesamt, regions, distrikt row
		if (!isHaendler)
			sumParents(regionList, root, aIsFlat);

		if (CollectionUtils.isEmpty(root.getChildren()))
			root.setLeaf(true);

		return resultSet;
	}

	private void sumChildAttrToParent(BCigdPenetrationsRateItemOTO aParent, BCigdPenetrationsRateItemOTO aChild) {
		aParent.setFinanceCount(checkIfNull(aParent.getFinanceCount()) + checkIfNull(aChild.getFinanceCount()));
		aParent.setLeasingCount(checkIfNull(aParent.getLeasingCount()) + checkIfNull(aChild.getLeasingCount()));
		aParent.setAndereCount(checkIfNull(aParent.getAndereCount()) + checkIfNull(aChild.getAndereCount()));
	}

	/**
	 * go through each node and add its attribute value to the parent sum (haendler -> distrikt -> region -> root node)
	 *
	 * @param aRegionList list of regions
	 * @param aRoot Haendlernetz gesamt root node
	 */
	private void sumParents(
			List<BCiPenetrationsRateItemOTO> aRegionList,
			BCigdPenetrationsRateItemOTO aRoot,
			boolean aIsFlat) {

		aRegionList.forEach(region -> {
			region.getChildren().forEach(distrikt -> {
				distrikt.getChildren().forEach(haendler -> {
					sumChildAttrToParent((BCigdPenetrationsRateItemOTO) distrikt, (BCigdPenetrationsRateItemOTO) haendler);
				});
				calcOtherAttributesAfterSum((BCigdPenetrationsRateItemOTO) distrikt, aIsFlat);
				sumChildAttrToParent((BCigdPenetrationsRateItemOTO) region, (BCigdPenetrationsRateItemOTO) distrikt);
			});
			calcOtherAttributesAfterSum((BCigdPenetrationsRateItemOTO) region, aIsFlat);
			sumChildAttrToParent(aRoot, (BCigdPenetrationsRateItemOTO) region);
		});
		calcOtherAttributesAfterSum(aRoot, aIsFlat);
	}

	private Long checkIfNull(Long value)
	{
		return (value== null ? 0 : value);
	}


	private void calcOtherAttributesAfterSum(BCigdPenetrationsRateItemOTO aOto, boolean aIsFlat) {
		var sum = checkIfNull(aOto.getFinanceCount())+checkIfNull(aOto.getLeasingCount())+checkIfNull(aOto.getAndereCount());

		aOto.setEndKundenAuslieferungenCount(sum);

		if (sum!=0) {
			var percentage = (((float) (checkIfNull(aOto.getFinanceCount()) + checkIfNull(aOto.getLeasingCount()))) / ((float) sum)) * (aIsFlat ? 1 : 100);

			double percRounded = percentage;
//			if (!aIsFlat) {
//				percRounded = Math.floor(percentage * 100) / 100.0;
//			}

			aOto.setPenetrationsRate((float) percRounded);
		}
		else
		{
			aOto.setPenetrationsRate(0f);
		}

	}

	private void initNode(BCcgdPenetrationsRateItemOTO aNode) {
		aNode.setIdItem(null);
		aNode.setName(null);
		aNode.setNodeTyp(null);
		aNode.setLeaf(true);
		aNode.setExpanded(false);
		aNode.setChildren(new ArrayList<>());
		aNode.setIdRegion(null);
		aNode.setIdDistrikt(null);
		aNode.setIdHaendler(null);
		aNode.setIdItem(null);
		aNode.setEndKundenAuslieferungenCount(0L);
		aNode.setFinanceCount(0L);
		aNode.setLeasingCount(0L);
		aNode.setAndereCount(0L);
		aNode.setPenetrationsRate(0f);
	}

	private void addToParentDistrikt(
			List<BCiPenetrationsRateItemOTO> aRegionList, Map<Long, BCigdPenetrationsRateItemOTO> aDistriktMap,
			BCcgdPenetrationsRateItemOTO aChild, String aDistrictName, String aRegionName,
			boolean aIsFlat,
			List<BCiPenetrationsRateItemOTO> aResultSet) {
		var parent = aDistriktMap.get(aChild.getIdDistrikt());
		if (parent == null) {
			parent = new BCcgdPenetrationsRateItemOTO();
			initNode((BCcgdPenetrationsRateItemOTO) parent);
			parent.setIdDistrikt(aChild.getIdDistrikt());
			parent.setIdItem(aChild.getIdDistrikt());
			parent.setNodeTyp(BCnPenetrationsRateNodeTyp.DISTRIKT);
			parent.setIdRegion(aChild.getIdRegion());
			parent.setName(aDistrictName);
			parent.setExpanded(false);
			parent.setLeaf(false);
			aDistriktMap.put(aChild.getIdDistrikt(), parent);
			addToParentRegion(aRegionList, parent, aRegionName, aIsFlat, aResultSet);
			if (aIsFlat)
				aResultSet.add(parent);
		}
		parent.getChildren().add(aChild);

	}

	private void addToParentRegion(
			List<BCiPenetrationsRateItemOTO> aRegionList,
			BCigdPenetrationsRateItemOTO aChild,
			String aRegionName,
			boolean aIsFlat,
			List<BCiPenetrationsRateItemOTO> aResultSet) {
		BCigdPenetrationsRateItemOTO parent;
		var parentIsThere = aRegionList.stream().filter(region -> Objects.equals(region.getIdRegion(), aChild.getIdRegion())).findFirst();
		if (parentIsThere.isEmpty()) {
			parent = new BCcgdPenetrationsRateItemOTO();
			initNode((BCcgdPenetrationsRateItemOTO) parent);
			parent.setIdRegion(aChild.getIdRegion());
			parent.setIdItem(aChild.getIdRegion());
			parent.setNodeTyp(BCnPenetrationsRateNodeTyp.REGION);
			parent.setLeaf(false);
			parent.setExpanded(false);
			parent.setName(aRegionName);
			aRegionList.add(parent);
			if (aIsFlat)
				aResultSet.add(parent);
		}
		else
			parent = (BCigdPenetrationsRateItemOTO) parentIsThere.get();

		parent.getChildren().add(aChild);
	}
}
