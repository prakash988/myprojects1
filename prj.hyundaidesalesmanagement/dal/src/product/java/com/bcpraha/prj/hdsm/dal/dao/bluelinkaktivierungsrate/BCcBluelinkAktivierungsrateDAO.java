package com.bcpraha.prj.hdsm.dal.dao.bluelinkaktivierungsrate;

import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.resolveColumnValue;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.apache.commons.lang3.time.DateUtils;
import org.hibernate.criterion.DetachedCriteria;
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
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsrateNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnShowDelivered;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCcgdBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCcgdBluelinkAktivierungsrateItemOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateItemOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCigdBluelinkAktivierungsrateItemOTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.bluelinkaktivierungsrate.BCcBluelinkAktivierungsrateFahrzeugEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcBluelinkAktivierungsrateDAO}
 * </p>
 * <p>
 * Description: BCcBluelinkAktivierungsrateDAO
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
public class BCcBluelinkAktivierungsrateDAO extends BCcCommonDAO implements BCiBluelinkAktivierungsrateDAO {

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

	private BCcBluelinkAktivierungsrateFahrzeugeForGridCriteriaBuilder createGridCriteriaBuilderForFahrzeuge() {
		return new BCcBluelinkAktivierungsrateFahrzeugeForGridCriteriaBuilder();
	}

	/**
	 * @param aDataFilter grid filter
	 * @param aFilterObj Set of information determining certain rows from the fahrzeuge browse (identity info and logical info).
	 * 		The information are grouped in the main grid and in the portlet as a sensitive link.
	 * @param aForExport the result set will contain all nodes (some might be in children[] otherwise)
	 * @return list of items
	 */
	@Override
	public List<BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO> getFahrzeugeItemList(
			BCiDataFilterITO<?> aDataFilter,
			BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj,
			boolean aForExport) {

		var criteriaBuilder = createGridCriteriaBuilderForFahrzeuge();

		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
		criteria.setResultTransformer(Transformers.aliasToBean(BCcgdBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO.class));
		createFilters(criteria, aFilterObj);

		List<BCiBluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO> list;

		if (!aForExport)
			list = findByCriteria(criteria, aDataFilter);
		else
			list = findAll(criteria);
		return list;
	}

	private void setStatusDatumRestriction(DetachedCriteria aCriteria, Date aStatusDatum) {
		var pureDate = DateUtils.truncate(aStatusDatum, Calendar.DAY_OF_MONTH);
		aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.STATUS_DATUM, pureDate));
	}

	private void createFilters(DetachedCriteria aCriteria, BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj) {
		setStatusDatumRestriction(aCriteria, aFilterObj.getStatusDatum());

		if (aFilterObj.getIdDistrikt() != null)
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.ID_DISTRIKT, aFilterObj.getIdDistrikt()));

		if (aFilterObj.getIdRegion() != null)
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.ID_REGION, aFilterObj.getIdRegion()));

		if (aFilterObj.getIdHaendler() != null)
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.ID_HAUPT_HAENDLER, aFilterObj.getIdHaendler()));

		if (aFilterObj.getShowOnlyDelivered() != null && aFilterObj.getShowOnlyDelivered() == BCnShowDelivered.SHOW_ONLY_DELIVERED)
			aCriteria.add(Restrictions.isNotNull(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.LIEFER_DATUM));

		switch (aFilterObj.getColumnType()) {
		case STUFE1_ZULASSUNG:
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.STUF1_ZULLASSUNG, Boolean.TRUE));
			break;
		case STUFE1_AKTIVIERUNG:
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.STUF1_AKTIVIERUNG, Boolean.TRUE));
			break;
		case STUFE1_NICHT_AKTIVIERUNG:
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.STUF1_ZULLASSUNG, Boolean.TRUE));
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.STUF1_AKTIVIERUNG, Boolean.FALSE));
			break;
		case STUFE2_ZULASSUNG:
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.STUF2_ZULLASSUNG, Boolean.TRUE));
			break;
		case STUFE2_AKTIVIERUNG:
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.STUF2_AKTIVIERUNG, Boolean.TRUE));
			break;
		case STUFE2_NICHT_AKTIVIERUNG:
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.STUF2_NICHT_AKTIVIERUNG, Boolean.TRUE));
			break;
		case IST_HDLZUL_KFZ_NICHTAKTIV:
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.IST_HDLZUL_KFZ_NICHT_AKTIV, Boolean.TRUE));
			break;
		case IST_KUNZUL_APP_NICHTAKTIV:
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.IST_KUNZUL_APP_NICHT_AKTIV, Boolean.TRUE));
			break;
		case IST_KUNZUL_KFZ_NICHTAKTIV:
			aCriteria.add(Restrictions.eq(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.IST_KUNZUL_KFZ_NICHT_AKTIV, Boolean.TRUE));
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
	public Long getFahrzeugeItemCount(BCiDataFilterITO<?> aDataFilter, BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj) {
		var criteriaBuilder = createGridCriteriaBuilderForFahrzeuge();
		DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);

		createFilters(criteria, aFilterObj);

		return this.getCount(criteria);
	}

	/**
	 * getBluelinkAktivierungsrateMinDate
	 *
	 * @return possible values for combobox status datum
	 */
	@Override
	public List<Date> getPossibleValuesForStatusDatum() {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcBluelinkAktivierungsrateFahrzeugEO.class);
		criteria.setProjection(Projections.distinct(Projections.property(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.STATUS_DATUM)));
		criteria.addOrder(Order.desc(BCcgEOMetadata.BLUELINK_AKTIVIERUNGSRATE_FAHRZEUG_EO.STATUS_DATUM));
		return findAll(criteria);
	}

	private BCcgdBluelinkAktivierungsrateItemOTO initRootNode() {
		var root = new BCcgdBluelinkAktivierungsrateItemOTO();

		initNode(root);
		root.setIdItem(-1L);
		root.setName(BCsLocalizator.getText(BCrgHDSMBundle.HANDLERNETZ_GESAMT));
		root.setNodeTyp(BCnBluelinkAktivierungsrateNodeTyp.GESAMT);
		root.setLeaf(false);
		root.setExpanded(true);

		//other attributes will be set in calculation process

		return root;
	}

	public BCiBluelinkAktivierungsrateItemOTO getPortletData(
			Date aStatusDatum,
			BCnShowDelivered aShowDelivered,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt) {
		String queryAsString =
				"EXEC UP_GET_BLUELINK_DATA :idRegion, :idDistrikt, :idHaendler, :statusDatum, :showOnlyDelivered, :isSum";

		Query query = this.currentSession().createSQLQuery(queryAsString);
		query.setParameter("idRegion", aIdRegion);
		query.setParameter("idDistrikt", aIdDistrikt);
		query.setParameter("idHaendler", aIdHaendler);
		query.setParameter("statusDatum", aStatusDatum);
		query.setParameter("showOnlyDelivered", aShowDelivered == BCnShowDelivered.SHOW_ONLY_DELIVERED);
		query.setParameter("isSum", 1);
		List<Object> obj = query.list();
		BCcgdBluelinkAktivierungsrateItemOTO oto = initRootNode();
		initNode(oto);
		if (CollectionUtils.isEmpty(obj))
			return oto;
		var row = (Object[]) obj.get(0);
		//cannot be null - when its null, it means the result set is empty
		if (intToLongWithCheck(row[0]) == null)
			return oto;

		int colIndex = 0;
		oto.setStuf1ZullassungCount(intToLongWithCheck(row[colIndex++]));
		oto.setStuf1AktivierungCount(intToLongWithCheck(row[colIndex++]));
		oto.setStuf2ZullassungCount(intToLongWithCheck(row[colIndex++]));
		oto.setStuf2AktivierungCount(intToLongWithCheck(row[colIndex++]));
		oto.setStuf2NichtAktivierungCount(intToLongWithCheck(row[colIndex++]));

		oto.setIstHdlzulKfzNichtAktiv(intToLongWithCheck(row[colIndex++]));
		oto.setIstKunzulKfzNichtAktiv(intToLongWithCheck(row[colIndex++]));
		oto.setIstKunzulAppNichtAktiv(intToLongWithCheck(row[colIndex++]));

		calcOtherAttributesAfterSum(oto);

		return oto;
	}

	private void processHaendlerRecord(
			BCcgdBluelinkAktivierungsrateItemOTO aOto,
			Object[] aObj, List<BCiBluelinkAktivierungsrateItemOTO> aRegionList,
			Map<Long, BCigdBluelinkAktivierungsrateItemOTO> aDistriktMap,
			boolean aIsFlat,
			List<BCiBluelinkAktivierungsrateItemOTO> aResultSet,
			boolean aIsHaendler
	) {
		int colIndex = 0;
		initNode(aOto);
		aOto.setNodeTyp(BCnBluelinkAktivierungsrateNodeTyp.HAENDLER);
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

		aOto.setStuf1ZullassungCount(intToLongWithCheck(aObj[colIndex++]));
		aOto.setStuf1AktivierungCount(intToLongWithCheck(aObj[colIndex++]));
		aOto.setStuf2ZullassungCount(intToLongWithCheck(aObj[colIndex++]));
		aOto.setStuf2AktivierungCount(intToLongWithCheck(aObj[colIndex++]));
		aOto.setStuf2NichtAktivierungCount(intToLongWithCheck(aObj[colIndex++]));

		//is possible it will be added one day
//
//		aOto.setIstHdlzulKfzNichtAktiv(intToLongWithCheck(aObj[colIndex++]));
//		aOto.setIstKunzulKfzNichtAktiv(intToLongWithCheck(aObj[colIndex++]));
//		aOto.setIstKunzulAppNichtAktiv(intToLongWithCheck(aObj[colIndex++]));

		calcOtherAttributesAfterSum(aOto);

		if (!aIsHaendler)
			addToParentDistrikt(aRegionList, aDistriktMap, aOto, districtName, regionName, aIsFlat, aResultSet);

		//if it's for export
		if (aIsFlat || aIsHaendler)
			aResultSet.add(aOto);

	}

	/**
	 * getBluelinkAktivierungsrateData
	 *
	 * @param aDate status datum
	 * @param aShowDelivered show only delivered cars
	 * @param aIdHaendler idHaendler
	 * @param aIdRegion idRegion
	 * @param aIdDistrikt idDistrikt
	 * @param aIsFlat the result set will contain all nodes (some might be in children[] otherwise)
	 * @return rows of main grid
	 */
	@Override
	public List<BCiBluelinkAktivierungsrateItemOTO> getData(
			Date aDate,
			BCnShowDelivered aShowDelivered,
			Long aIdHaendler,
			Long aIdRegion,
			Long aIdDistrikt,
			boolean aIsFlat) {
		List<BCiBluelinkAktivierungsrateItemOTO> resultSet = new ArrayList<>();

		String queryAsString =
				"EXEC UP_GET_BLUELINK_DATA :idRegion, :idDistrikt, :idHaendler, :statusDatum, :showOnlyDelivered, :isSum";

		Query query = this.currentSession().createSQLQuery(queryAsString);
		query.setParameter("idRegion", aIdRegion);
		query.setParameter("idDistrikt", aIdDistrikt);
		query.setParameter("idHaendler", aIdHaendler);
		query.setParameter("statusDatum", aDate);
		query.setParameter("showOnlyDelivered", aShowDelivered == BCnShowDelivered.SHOW_ONLY_DELIVERED);
		query.setParameter("isSum", 0);
		List result = query.list();

		boolean isHaendler = aIdHaendler != null;

		// add to its parent and also to the root
		// the root (gesamt) is the first record in the result list
		BCcgdBluelinkAktivierungsrateItemOTO root = initRootNode();
		if (!isHaendler)
			resultSet.add(root);

		var distriktMap = new HashMap<Long, BCigdBluelinkAktivierungsrateItemOTO>(); //ID -> distrikt
		var regionList = root.getChildren(); //ID -> distrikt

		for (Object aO : result) {
			BCcgdBluelinkAktivierungsrateItemOTO oto = new BCcgdBluelinkAktivierungsrateItemOTO();
			var obj = (Object[]) aO;
			if (obj[0] == null) // when id of item is null then the result set is empty
				return resultSet;
			processHaendlerRecord(oto, obj, regionList, distriktMap, aIsFlat, resultSet, isHaendler);
		}
		//haendler is not allowed to see gesamt, regions, distrikt row
		if (!isHaendler)
			sumParents(regionList, root);

		if (CollectionUtils.isEmpty(root.getChildren()))
			root.setLeaf(true);

		return resultSet;
	}

	private void sumChildAttrToParent(BCigdBluelinkAktivierungsrateItemOTO aParent, BCigdBluelinkAktivierungsrateItemOTO aChild) {
		aParent.setStuf1ZullassungCount(aParent.getStuf1ZullassungCount() + aChild.getStuf1ZullassungCount());
		aParent.setStuf2ZullassungCount(aParent.getStuf2ZullassungCount() + aChild.getStuf2ZullassungCount());
		aParent.setStuf1AktivierungCount(aParent.getStuf1AktivierungCount() + aChild.getStuf1AktivierungCount());
		aParent.setStuf2AktivierungCount(aParent.getStuf2AktivierungCount() + aChild.getStuf2AktivierungCount());

		aParent.setStuf2NichtAktivierungCount(aParent.getStuf2NichtAktivierungCount() + aChild.getStuf2NichtAktivierungCount());

		aParent.setIstHdlzulKfzNichtAktiv(aParent.getIstHdlzulKfzNichtAktiv() + aChild.getIstHdlzulKfzNichtAktiv());
		aParent.setIstKunzulKfzNichtAktiv(aParent.getIstKunzulKfzNichtAktiv() + aChild.getIstKunzulKfzNichtAktiv());
		aParent.setIstKunzulAppNichtAktiv(aParent.getIstKunzulAppNichtAktiv() + aChild.getIstKunzulAppNichtAktiv());
	}

	/**
	 * go through each node and add its attribute value to the parent sum (haendler -> distrikt -> region -> root node)
	 *
	 * @param aRegionList list of regions
	 * @param aRoot Haendlernetz gesamt root node
	 */
	private void sumParents(
			List<BCiBluelinkAktivierungsrateItemOTO> aRegionList,
			BCigdBluelinkAktivierungsrateItemOTO aRoot) {

		aRegionList.forEach(region -> {
			region.getChildren().forEach(distrikt -> {
				distrikt.getChildren().forEach(haendler -> {
					sumChildAttrToParent((BCigdBluelinkAktivierungsrateItemOTO) distrikt, (BCigdBluelinkAktivierungsrateItemOTO) haendler);
				});
				calcOtherAttributesAfterSum((BCigdBluelinkAktivierungsrateItemOTO) distrikt);
				sumChildAttrToParent((BCigdBluelinkAktivierungsrateItemOTO) region, (BCigdBluelinkAktivierungsrateItemOTO) distrikt);
			});
			calcOtherAttributesAfterSum((BCigdBluelinkAktivierungsrateItemOTO) region);
			sumChildAttrToParent(aRoot, (BCigdBluelinkAktivierungsrateItemOTO) region);
		});
		calcOtherAttributesAfterSum(aRoot);
	}

	private void calcOtherAttributesAfterSum(BCigdBluelinkAktivierungsrateItemOTO aNode) {
		aNode.setStuf1NichtAktivierungCount(aNode.getStuf1ZullassungCount() - aNode.getStuf1AktivierungCount());

		if (aNode.getStuf1ZullassungCount() != 0)
			aNode.setStuf1Quote((((float) aNode.getStuf1AktivierungCount()) / aNode.getStuf1ZullassungCount()) * 100); // in percentage
		if (aNode.getStuf2ZullassungCount() != 0)
			aNode.setStuf2Quote((((float) aNode.getStuf2AktivierungCount()) / aNode.getStuf2ZullassungCount()) * 100); // in percentage

	}

	private void initNode(BCcgdBluelinkAktivierungsrateItemOTO aNode) {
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
		aNode.setStuf1ZullassungCount(0L);
		aNode.setStuf1AktivierungCount(0L);
		aNode.setStuf1NichtAktivierungCount(0L);
		aNode.setStuf1Quote(0f);
		aNode.setStuf2ZullassungCount(0L);
		aNode.setStuf2AktivierungCount(0L);
		aNode.setStuf2NichtAktivierungCount(0L);
		aNode.setStuf2Quote(0f);
		aNode.setIstHdlzulKfzNichtAktiv(0L);
		aNode.setIstKunzulKfzNichtAktiv(0L);
		aNode.setIstKunzulAppNichtAktiv(0L);
	}

	private void addToParentDistrikt(
			List<BCiBluelinkAktivierungsrateItemOTO> aRegionList, Map<Long, BCigdBluelinkAktivierungsrateItemOTO> aDistriktMap,
			BCcgdBluelinkAktivierungsrateItemOTO aChild, String aDistrictName, String aRegionName,
			boolean aIsFlat,
			List<BCiBluelinkAktivierungsrateItemOTO> aResultSet) {
		var parent = aDistriktMap.get(aChild.getIdDistrikt());
		if (parent == null) {
			parent = new BCcgdBluelinkAktivierungsrateItemOTO();
			initNode((BCcgdBluelinkAktivierungsrateItemOTO) parent);
			parent.setIdDistrikt(aChild.getIdDistrikt());
			parent.setIdItem(aChild.getIdDistrikt());
			parent.setNodeTyp(BCnBluelinkAktivierungsrateNodeTyp.DISTRIKT);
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
			List<BCiBluelinkAktivierungsrateItemOTO> aRegionList,
			BCigdBluelinkAktivierungsrateItemOTO aChild,
			String aRegionName,
			boolean aIsFlat,
			List<BCiBluelinkAktivierungsrateItemOTO> aResultSet) {
		BCigdBluelinkAktivierungsrateItemOTO parent;
		var parentIsThere = aRegionList.stream().filter(region -> Objects.equals(region.getIdRegion(), aChild.getIdRegion())).findFirst();
		if (parentIsThere.isEmpty()) {
			parent = new BCcgdBluelinkAktivierungsrateItemOTO();
			initNode((BCcgdBluelinkAktivierungsrateItemOTO) parent);
			parent.setIdRegion(aChild.getIdRegion());
			parent.setIdItem(aChild.getIdRegion());
			parent.setNodeTyp(BCnBluelinkAktivierungsrateNodeTyp.REGION);
			parent.setLeaf(false);
			parent.setExpanded(false);
			parent.setName(aRegionName);
			aRegionList.add(parent);
			if (aIsFlat)
				aResultSet.add(parent);
		}
		else
			parent = (BCigdBluelinkAktivierungsrateItemOTO) parentIsThere.get();

		parent.getChildren().add(aChild);
	}
}
