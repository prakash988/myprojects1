/**
 * Analysis Portlet Controller
 *
 * @author Vivek.gn
 * @since 19-04-2021
 */
Ext.define('SDBP.view.dashboard.analysis.AnalysisPortletController', {
    extend: 'VWG.component.dashboard.PortletController',
    alias: 'controller.sdbpAnalysisPortletController',

    requires: [
        'BC.utils.LinkUtils',
        'BC.utils.RequestUtils',
        'SDBP.EnumMetadata',
        'SDBP.modelGen.budget.analysis.BudgetAnalysisOverviewOTOModel',
        'SDBP.view.planning.monetary.budget.analysis.BudgetAnalysisBrowseTab'
    ],

    onRefresh: function(){
        const me = this,
            v = me.getView(),
            vm = me.getViewModel();

        me.setLoading(true);

        BC.utils.RequestUtils
            .ajax({
                url: 'budget/readBudgetAnalysisOverview.json',
                tContext: vm.get('tContext')
            })
            .then(function (result) {
                    /** @type {SDBP.modelGen.budget.analysis.BudgetAnalysisOverviewOTOModel} data */
                    var data = result.data;
                    if (result.success && data) {
                        vm.set('analysisPortletData', data);
                    }
                }
            ).always(me.setLoading.bind(me, false))
            .done();
    },

    linkRenderer: function (value, fld) {
        var gridConfigCode = SDBP.EnumMetadata.grid.BudgetAnalysisGridViewType.constants.DEFAULT.name;
        if (fld.name === SDBP.modelGen.budget.analysis.BudgetAnalysisOverviewOTOModel.metadata.privateAnalyseCount.name) {
            gridConfigCode = SDBP.EnumMetadata.grid.BudgetAnalysisGridViewType.constants.PRIVATE_VISIBILITY.name;
        } else if (fld.name === SDBP.modelGen.budget.analysis.BudgetAnalysisOverviewOTOModel.metadata.sharedAnalyseCount.name) {
            gridConfigCode = SDBP.EnumMetadata.grid.BudgetAnalysisGridViewType.constants.SHARED_VISIBILITY.name;
        }

        return BC.utils.LinkUtils.generateLink(value, function () {
            SDBP.MainTabPanel.openTab({
                xtype: 'sdbpBudgetAnalysisBrowseTab',
                viewModel: {
                    data: {
                        gridConfigCode: gridConfigCode
                    }
                }
            });
        });
    },

    onImageButtonClick: function () {
        SDBP.MainTabPanel.openTab({
            xtype: 'sdbpBudgetAnalysisBrowseTab',
            viewModel: {
                data: {
                    gridConfigCode: SDBP.EnumMetadata.grid.BudgetAnalysisGridViewType.constants.DEFAULT.name
                }
            }
        });
    }
});