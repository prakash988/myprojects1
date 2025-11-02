/**
 *
 * @author adam.dressler
 * @since 15.02.2019
 */
Ext.define('SDSC.community.widgets.competition.overview.CompetitionOverviewWidgetViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdscCompetitionOverviewWidgetViewModel',

    stores: {},

    data: {
        hideSalesmanStatus: false,
        linkButtonHidden: true
    }
});