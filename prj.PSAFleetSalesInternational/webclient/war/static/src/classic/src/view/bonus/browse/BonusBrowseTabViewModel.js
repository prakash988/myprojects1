/**
 * Bonus Browse Tab ViewModel
 *
 * @author bretislav.kindl
 * @since 28.07.2021
 */
Ext.define('PSAFS.view.bonus.browse.BonusBrowseTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsBonusBrowseTabViewModel',

    data: {
        customerId: null,
        gridConfig: {
            gridConfigCode: PSAFS.EnumMetadata.grid.ProtocolGridViewType.constants.DEFAULT.name
        },
        bonusId: null,
        excludedCustomerIdList: null
    }
});