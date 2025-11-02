package com.bcpraha.prj.hdsm.dal.dao.anfrage;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.criterion.BCcAbstractCriteriaBuilder;
import com.bcpraha.common.hibernate.criterion.BCcDetachedCriteria;
import com.bcpraha.prj.hdsm.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcVBdKulanzAnlassEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

/**
 * <p>
 * Title: {@link BCcAnfrageAnlassForGridCriteriaBuilder}
 * </p>
 * <p>
 * Description: anfrage anlass grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 27.04.2023 15:40
 */
public class BCcAnfrageAnlassForGridCriteriaBuilder extends BCcAbstractCriteriaBuilder<BCcDetachedCriteria> {
    private String kulanzAnlassAlias;

    @Override
    protected void initBuilder(String aCriteriaBuilderAlias) {
        super.initBuilder(aCriteriaBuilderAlias);

        kulanzAnlassAlias = resolveEntityAlias("kulanzanlass", aCriteriaBuilderAlias);
    }

    @Override
    protected BCcDetachedCriteria createCriteria(BCcDataId aTransactionId) {
        return BCcDetachedCriteria.forClass(BCcVBdKulanzAnlassEO.class, kulanzAnlassAlias);
    }

    @Override
    protected void addSingleItemCriterion(BCcDetachedCriteria aDetachedCriteria, BCcDataId aKulanzAnlassId) {
        aDetachedCriteria.add(Restrictions.eq(
                resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.ID_KULANZ_ANLASS),
                aKulanzAnlassId));
    }

    @Override
    protected ProjectionList buildProjectionList() {
        ProjectionList projectionList = Projections.projectionList();

        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.ID_KULANZ_ANLASS)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.ID_ANFRAGE_ANLASS);
        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.AKTIV)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.AKTIV);
        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.TYP_BEZEICHNUNG)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.ANFRAGE_TYP_BEZEICHNUNG);
        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.BEZEICHNUNG)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.BEZEICHNUNG);
        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.CREATE_DATE)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.CREATE_DATE);
        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.CREATE_USER)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.CREATE_USER);
        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.DATUM_VORBEREITET)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.DATUM_VORBEREITET);
        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.BENUTZER_ALS_VORBEREITET)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.BENUTZER_ALS_VORBEREITET);
        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.DATUM_GEPRUEFT)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.DATUM_GEPRUEFT);
        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.BENUTZER_ALS_GEPRUEFT_DURCH)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.BENUTZER_ALS_GEPRUEFT_DURCH);
        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.IST_GEPRUEFT)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.IST_GEPRUEFT);
        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.IS_ANLASS_USED_BY_KULANZ)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.IS_ANLASS_USED_BY_KULANZ);
        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.CHANGE_DATE)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.CHANGE_DATE);

        projectionList.add(
                Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.ID_BENUTZER_ALS_VORBEREITET)),
                BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.ID_BENUTZER_ALS_VORBEREITET);
        projectionList.add(
            Projections.property(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.PROGRAM_CODE)),
            BCcgTOMetadata.ANFRAGE_ANFRAGE_ANLASS_BROWSE_VIEW_ITEM_OTO.ANFRAGE_TYP_CODE);

        return projectionList;
    }

    @Override
    protected void addDefaultOrder(BCcDetachedCriteria aCriteria) {
        aCriteria.addOrder(Order.desc(resolvePropertyName(kulanzAnlassAlias, BCcgEOMetadata.V_BD_KULANZ_ANLASS_EO.ID_KULANZ_ANLASS)),true);
    }
}
