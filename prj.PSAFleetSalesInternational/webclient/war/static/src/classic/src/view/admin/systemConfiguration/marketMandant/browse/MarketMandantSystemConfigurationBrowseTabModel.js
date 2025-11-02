/**
 * Market Mandant System Configuration Browse Tab ViewModel
 *
 * @author mariia.myhulia
 * @since 07.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.marketMandant.browse.MarketMandantSystemConfigurationBrowseTabModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsMarketMandantSystemConfigurationBrowseTabModel',

    mixins: ['BC.data.mixin.TContextModelMixin'],

    data: {
        marketId: null
    }
});