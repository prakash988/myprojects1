/**
 * Profitability Study Data Sub Tab Controller
 *
 * @author bretislav.kindl
 * @since 01.11.2022
 */
Ext.define('PSAFS.view.protocol.detail.request.subTabs.profitabilityStudyData.ProfitabilityStudyDataSubTabController', {
    extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsProfitabilityStudyDataSubTabController',

    requires: [
        'PSAFS.i18n'
    ],

    onRefresh: function(){
        const vm = this.getViewModel(),
            me = this,
            view = me.getView(),
            params = {
                protocolRequestId: vm.get('protocolRequestId')
            };

        view.setLoading(true);

        BC.utils.RequestUtils
            .ajax({
                url: 'protocolRequest/readProfitabilityStudyData.json',
                params: BC.utils.RequestUtils.encodeRequestParams(params),
                tContext: vm.get('tContext')
            })
            .then(function (result) {

                const data = result.data;

                if (result.success && data) {
                   vm.set('profitabilityStudyData', data);
                }
            }).always(view.setLoading.bind(view, false))
            .done();
    }
});