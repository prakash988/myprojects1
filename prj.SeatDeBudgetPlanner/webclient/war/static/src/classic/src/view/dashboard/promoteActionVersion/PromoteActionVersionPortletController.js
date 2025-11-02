/**
 * Version Overview Portlet Controller
 *
 * @author Vivek.gn
 * @since 09-06-2020
 */
Ext.define('SDBP.view.dashboard.promoteActionVersion.PromoteActionVersionPortletController', {
	extend: 'VWG.component.dashboard.PortletController',
	alias: 'controller.sdbpPromoteActionVersionPortletController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.PromoteActionVersionOverviewOTOModel',
		'SDBP.view.planning.monetary.PromoteActionVersionBrowseTab'
	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel();

		me.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'promoteAction/readPromoteActionVersionOverview.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/** @type {SDBP.modelGen.planning.monetary.action.PromoteActionVersionOverviewOTOModel} data */
					var data = result.data;
					if (result.success && data) {
						vm.set('versionOverviewPortletData', data);
						vm.set('completeVersionOverviewName', SDBP.i18n.text.ZUR_KOMPLETTUBERSICHT);
					}
				}
			).always(me.setLoading.bind(me, false))
			.done();
	},

	linkRenderer: function (value, fld) {
		var gridConfigCode = SDBP.EnumMetadata.grid.PromoteActionVersionGridViewType.constants.DEFAULT.name,
			permissionLevel = this.getViewModel().getData().versionOverviewPortletData;

		if (fld.name === SDBP.modelGen.planning.monetary.action.PromoteActionVersionOverviewOTOModel.metadata.budgetPendingApprovalCount.name) {
			gridConfigCode = SDBP.EnumMetadata.grid.PromoteActionVersionGridViewType.constants.BUDGET_PENDING_APPROVAL.name;
		} else if (fld.name === SDBP.modelGen.planning.monetary.action.PromoteActionVersionOverviewOTOModel.metadata.tocPendingApprovalCount.name) {
			gridConfigCode = SDBP.EnumMetadata.grid.PromoteActionVersionGridViewType.constants.TOC_PENDING_APPROVAL.name;
		} else if (fld.name === SDBP.modelGen.planning.monetary.action.PromoteActionVersionOverviewOTOModel.metadata.budgetPendingApprovalTotalCount.name) {
			gridConfigCode = SDBP.EnumMetadata.grid.PromoteActionVersionGridViewType.constants.TOTAL_BUDGET_PENDING_APPROVAL.name;
		} else if (fld.name === SDBP.modelGen.planning.monetary.action.PromoteActionVersionOverviewOTOModel.metadata.tocPendingApprovalTotalCount.name) {
			gridConfigCode = SDBP.EnumMetadata.grid.PromoteActionVersionGridViewType.constants.TOTAL_TOC_PENDING_APPROVAL.name;
		}

		if (!Ext.isEmpty(permissionLevel)) {
			if (permissionLevel.viewPromoteActionVersionListPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
				return BC.utils.LinkUtils.generateLink(value, function () {
					SDBP.MainTabPanel.openTab({
						xtype: 'sdbpPromoteActionVersionBrowseTab',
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
			xtype: 'sdbpPromoteActionVersionBrowseTab',
			viewModel: {
				data: {
					gridConfigCode: SDBP.EnumMetadata.grid.PromoteActionVersionGridViewType.constants.DEFAULT.name
				}
			}
		});
	}
});