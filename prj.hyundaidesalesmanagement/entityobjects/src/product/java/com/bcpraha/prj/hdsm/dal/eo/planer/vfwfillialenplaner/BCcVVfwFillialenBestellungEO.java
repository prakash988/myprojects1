package com.bcpraha.prj.hdsm.dal.eo.planer.vfwfillialenplaner;

import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.planer.BCcAbstractPlanerBestellungEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVVfwFillialenBestellungEO}
 * </p>
 * <p>
 * Description: View for Vfw Fillialen Bestellung for jahr 2022
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 25-02-2022 14:56
 */
@Immutable
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.V_VFW_FILLIALEN_BESTELLUNG_ENTITY.ENTITY_NAME)
public class BCcVVfwFillialenBestellungEO extends BCcAbstractPlanerBestellungEO {

}