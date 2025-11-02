/**
 * Baseline Budget Portlet Controller
 *
 * @author Vivek.gn
 * @since 20-04-2021
 */
Ext.define('SDBP.view.dashboard.baselineBudget.BaselineBudgetPortletController', {
	extend: 'VWG.component.dashboard.PortletController',
	alias: 'controller.sdbpBaselineBudgetPortletController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.view.planning.monetary.budget.BaselineBudgetBrowseTab'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		me.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'budget/readBaselineBudgetOverview.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/** @type {SDBP.modelGen.budget.baseline.BaselineBudgetOverviewOTOModel} data */
					var data = result.data;
					if (result.success && data) {
						vm.set('baselineBudgetPortletData', data);
						vm.set('completeOverviewName', SDBP.i18n.text.ZUR_KOMPLETTUBERSICHT);
					}
				}
			).always(me.setLoading.bind(me, false))
			.done();
	},

	linkRenderer: function (value, fld) {
		const gridConfigCode = SDBP.EnumMetadata.grid.BaselineBudgetGridViewType.constants.DEFAULT.name,
			permissionLevel = this.getViewModel().getData().baselineBudgetPortletData;

		/*if (fld.name === SDBP.modelGen.planning.monetary.action.PromoteActionVersionOverviewOTOModel.metadata.budgetPendingApprovalCount.name) {
			gridConfigCode = SDBP.EnumMetadata.grid.PromoteActionVersionGridViewType.constants.BUDGET_PENDING_APPROVAL.name;
		} else if (fld.name === SDBP.modelGen.planning.monetary.action.PromoteActionVersionOverviewOTOModel.metadata.tocPendingApprovalCount.name) {
			gridConfigCode = SDBP.EnumMetadata.grid.PromoteActionVersionGridViewType.constants.TOC_PENDING_APPROVAL.name;
		}*/

		if (!Ext.isEmpty(permissionLevel)) {
			if (permissionLevel.viewBaselineBudgetListPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
				return BC.utils.LinkUtils.generateLink(value, function () {
					SDBP.MainTabPanel.openTab({
						xtype: 'sdbpBaselineBudgetBrowseTab',
						viewModel: {
							data: {
								gridConfigCode: gridConfigCode
							}
						}
					});
				});
			} else {
				return value;
			}
		} else {
			return value;
		}
	},

	onImageButtonClick: function () {
		SDBP.MainTabPanel.openTab({
			xtype: 'sdbpBaselineBudgetBrowseTab',
			viewModel: {
				data: {
					gridConfigCode: SDBP.EnumMetadata.grid.BaselineBudgetGridViewType.constants.DEFAULT.name
				}
			}
		});
	}
});