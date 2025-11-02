package com.bcpraha.prj.hdsm.dal.dao.anfrage;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageAnlassLoesungTyp;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassLoesungEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzTypEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCsEOAliases;
import org.hibernate.criterion.*;
import org.hibernate.transform.Transformers;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;
import java.util.List;
import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

/**
 * <p>
 * Title: {@link BCcAnfrageAnlassDAO}
 * </p>
 * <p>
 * Description: anfrage anlass dao
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 27.04.2023 13:15
 */
@Repository
public class BCcAnfrageAnlassDAO extends BCcCommonDAO implements BCiAnfrageAnlassDAO {

    @Override
    public List<BCiAnfrageAnlassBrowseViewItemOTO> getBrowseItemList(BCiDataFilterITO<?> aDataFilter) {
        BCcAnfrageAnlassForGridCriteriaBuilder criteriaBuilder = new BCcAnfrageAnlassForGridCriteriaBuilder();
        DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, true, true);
        criteria.setResultTransformer(Transformers.aliasToBean(BCcgdAnfrageAnlassBrowseViewItemOTO.class));
        return findByCriteria(criteria, aDataFilter);
    }

    @Override
    public Long getBrowseTotalCountOfItems(BCiDataFilterITO<?> aDataFilter) {
        BCcAnfrageAnlassForGridCriteriaBuilder criteriaBuilder = new BCcAnfrageAnlassForGridCriteriaBuilder();
        DetachedCriteria criteria = criteriaBuilder.buildCriteria(null, aDataFilter, false, false);
        return this.getCount(criteria);
    }

    @Override
    public BCcKulanzAnlassEO getAnfrageAnlassEntity(Long aIdAnfrageAnlass) {
        DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzAnlassEO.class, "ka");
        criteria.add(Restrictions.eq(resolvePropertyName("ka", BCcgEOMetadata.KULANZ_ANLASS_EO.ID_KULANZ_ANLASS), aIdAnfrageAnlass));
        return findUniqueResult(criteria, true);
    }

    @Override
    public void updateAnfrageAnlass(BCcKulanzAnlassEO aAnfrageAnlassEntity) {
        updateData(aAnfrageAnlassEntity);
    }

    @Override
    public boolean isAnfrageAnlassInUse(Long aIdAnfrageAnlass) {
        DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEO.class);
        criteria.createAlias(BCcgEOMetadata.KULANZ_EO.KULANZ_ANLASS, BCsEOAliases.KULANZ_ANLASS_ALIAS);

        criteria.add(Restrictions.eq(
            BCcgEOMetadata.KULANZ_EO.KULANZ_ANLASS + "." + BCcgEOMetadata.KULANZ_ANLASS_EO.ID_KULANZ_ANLASS,
            aIdAnfrageAnlass));

        Long count = this.getCount(criteria);
        return count.compareTo(0L) > 0;
    }

    @Override
    public void deleteAnfrageAnlassEntity(BCcKulanzAnlassEO aAnfrageAnlassEO) {
        deleteData(aAnfrageAnlassEO);
    }

    @Override
    public Boolean isAnfrageAnlassLoesungInUse(Long aIdAnfrageAnlassLoesung) {

        DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEO.class);

        criteria.add(Restrictions.eq(
                BCcgEOMetadata.KULANZ_EO.KULANZ_ANLASS_LOESUNG + "." + BCcgEOMetadata.KULANZ_ANLASS_LOESUNG_EO.ID_KULANZ_ANLASS_LOESUNG,
            aIdAnfrageAnlassLoesung));

        Long count = this.getCount(criteria);
        return count.compareTo(0L) > 0;

    }

    @Override
    public BCcKulanzTypEO getAnfrageTyp(BCnAnfrageTypProgramCode aAnfrageTypProgramCode) {
        DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzTypEO.class);
        criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_TYP_EO.PROGRAM_CODE, aAnfrageTypProgramCode));
        return findUniqueResult(criteria,true);
    }

    @Override
    public Long insertKulanzAnlass(final BCcKulanzAnlassEO aKulanzAnlassEO) {
        return (Long) this.getHibernateTemplate().save(aKulanzAnlassEO);
    }

    @Override
    public boolean existsAnfrageAnlassWithName(Long aIdKulanzAnlass, BCcKulanzTypEO aKulanzTyp, String aBezeichnung) {
        DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzAnlassEO.class);
        criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_ANLASS_EO.KULANZ_TYP, aKulanzTyp));

        if (StringUtils.hasText(aBezeichnung)) {
            criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_ANLASS_EO.BEZEICHNUNG, aBezeichnung));
        }

        if (aIdKulanzAnlass != null) {
            criteria.add(Restrictions.ne(BCcgEOMetadata.KULANZ_ANLASS_EO.ID_KULANZ_ANLASS, aIdKulanzAnlass));
        }

        criteria.setProjection(Projections.property(BCcgEOMetadata.KULANZ_ANLASS_EO.ID_KULANZ_ANLASS));

        List<Long> idList = this.findAll(criteria);
        return idList.size() > 0;
    }

    @Override
    public void updateKulanzAnlass(final BCcKulanzAnlassEO aKulanzAnlassEntity) {
        this.getHibernateTemplate().saveOrUpdate(aKulanzAnlassEntity);
    }

    @Override
    public Long insertAnfrageAnlass(BCcKulanzAnlassEO aAnfrageAnlassEO) {
        return null;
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
    public List<BCiAnfrageLoesungItemOTO> getAnfrageAnlassLoesungList4Combo(final Long aIdAnfrageAnlassLoesung, Long aIdAnfrageAnlass, BCnAnfrageAnlassLoesungTyp aTyp) {
        DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzAnlassLoesungEO.class);

        criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_ANLASS_LOESUNG_EO.TYP, aTyp));

        criteria.add(Restrictions.eq(
                BCcgEOMetadata.KULANZ_ANLASS_LOESUNG_EO.KULANZ_ANLASS + "." + BCcgEOMetadata.KULANZ_ANLASS_EO.ID_KULANZ_ANLASS,
                aIdAnfrageAnlass));

        ProjectionList pl = Projections.projectionList();
        pl.add(
                Projections.property(BCcgEOMetadata.KULANZ_ANLASS_LOESUNG_EO.ID_KULANZ_ANLASS_LOESUNG),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_LOESUNG_ITEM_OTO.ID);
        pl.add(
                Projections.property(BCcgEOMetadata.KULANZ_ANLASS_LOESUNG_EO.BESCHREIBUNG),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_LOESUNG_ITEM_OTO.BESCHREIBUNG);
        pl.add(
                Projections.property(BCcgEOMetadata.KULANZ_ANLASS_LOESUNG_EO.BEZEICHNUNG),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_LOESUNG_ITEM_OTO.TEXT);

        criteria.setProjection(pl);
        criteria.setResultTransformer(Transformers.aliasToBean(BCcgdAnfrageLoesungItemOTO.class));
        criteria.addOrder(Order.asc(BCcgEOMetadata.KULANZ_ANLASS_LOESUNG_EO.BEZEICHNUNG));

        List<BCiAnfrageLoesungItemOTO> result = this.findAll(criteria);
        return result;
    }

    @Override
    public BCcKulanzAnlassEO getKulanzAnlassEntity(Long aIdKulanzAnlass) {
        DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzAnlassEO.class);
        criteria.createAlias(BCcgEOMetadata.KULANZ_ANLASS_EO.KULANZ_TYP, BCsEOAliases.KULANZ_TYP_ALIAS);

        criteria.add(Restrictions.idEq(aIdKulanzAnlass));
        BCcKulanzAnlassEO result = this.findUniqueResult(criteria);
        return result;
    }

    @Override
    public BCcKulanzAnlassLoesungEO getKulanzAnlassLoesungEntity(final Long aIdKulanzAnlassLoesung) {
        DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzAnlassLoesungEO.class);
        criteria.add(Restrictions.idEq(aIdKulanzAnlassLoesung));

        BCcKulanzAnlassLoesungEO result = this.findUniqueResult(criteria);
        return result;
    }
}
