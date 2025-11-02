package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

/**
 * <p>
 * Title: {@link BCiSourceDataImporterNonTransactionalFacade}
 * </p>
 * <p>
 * Description: Interface to the facade encapsulating Hyundai data import - Bestellung, Haendler, MVZ. There might come a big amount of source
 * data and the import might be slow, because of slow access to source records. But the import should not block other system activities.
 * That´s why it starts small transactions and imports each record in a new transaction.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 4/5/2019 7:19 AM
 */
public interface BCiSourceDataImporterNonTransactionalFacade extends BCiNoTransactionalFacade {


}
