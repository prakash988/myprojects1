/**
 * Protocol Request Browse ViewModel
 *
 * @author Vivek.gn
 * @since 09-03-2021
 */
Ext.define('PSAFS.view.protocol.ProtocolRequestBrowseViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsProtocolRequestBrowseViewModel',

    data: {
        customerId: null,
        gridConfig: {
            gridConfigCode: PSAFS.EnumMetadata.grid.ProtocolGridViewType.constants.DEFAULT.name,
        },
        responsibleUserId: null,
        protocolIdFilter: null,
    }
});