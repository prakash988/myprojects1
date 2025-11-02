/**
 * Main Navigation Bar
 *
 * @author Vivek.gn
 * @since 22-04-2020
 */
Ext.define('SDBP.component.main.MainNavigationBar', {
	extend: 'VWG.component.main.toolbar.MainNavigationBar',
	alias: 'widget.sdbpMainNavigationBar',

	requires: [
		'BCQRZ.view.job.QuartzJobBrowseTab',
		'EXT.i18n',
		'EXT.i18n.Localizator',
		'Ext.button.Button',
		'SDBP.i18n',
		'SDBP.modelGen.session.UserActionPermissionsOTOModel',
		'VWG.component.menu.Menu'
	],

	uses: [
		'SDBP.EnumMetadata',
		'SDBP.view.admin.parameter.PlanningParameterTab',
		'SDBP.view.carModel.browse.CarModelBrowseGrid',
		'SDBP.view.carModelSet.browse.CarModelSetBrowseGrid',
		'SDBP.view.carModelSet.browse.CarModelSetBrowseGrid',
		'SDBP.view.admin.customerCategory.browse.CustomerCategoryStructureBrowseTab',
		'SDBP.view.dashboard.DashboardTab',
		'SDBP.view.planning.PlanningTab',
		'SDBP.view.planning.monetary.PromoteActionBrowseTab',
		'SDBP.view.planning.monetary.PromoteActionVersionBrowseTab',
		'SDBP.view.planning.monetary.budget.BaselineBudgetBrowseTab',
		'SDBP.view.planning.monetary.budget.BaselineBudgetBrowseTab',
		'SDBP.view.planning.monetary.budget.analysis.BudgetAnalysisBrowseTab',
		'SDBP.view.textBlock.browse.TextBlockBrowseTab'
	],

	toolbarItems: [
		{
			xtype: 'button',
			text: SDBP.i18n.text.component.main.MainNavigationBar.button.HOME,
			permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewHomeDashboard.name,
			handler: function () {
				SDBP.MainTabPanel.openTab({ xtype: 'sdbpDashboardTab' });
			}
		},
		{
			xtype: 'button',
			text: SDBP.i18n.text.component.main.MainNavigationBar.button.capitalized.PROMOTE_ACTION_LIST,
			permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewPromoteActionListPermissionLevel.name,
			handler: function () {
				SDBP.MainTabPanel.openTab({ xtype: 'sdbpPromoteActionBrowseTab' });
			}
		},
		{
			xtype: 'button',
			text: SDBP.i18n.text.component.main.MainNavigationBar.button.capitalized.PROMOTE_ACTION_PLANNING_VERSION_LIST,
			permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewPromoteActionPlanningVersionListPermissionLevel.name,
			//
			handler: function () {
				SDBP.MainTabPanel.openTab({ xtype: 'sdbpPromoteActionVersionBrowseTab' });
			}
		},
		{
			xtype: 'button',
			text: SDBP.i18n.text.component.main.MainNavigationBar.button.BASELINE_BUDGET,
			menu: {
				xtype: 'vwgMenu',
				items: [
					{
						text: SDBP.i18n.text.component.main.MainNavigationBar.button.BASELINE_BUDGET_LIST,
						permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewBaselineBudgetListPermissionLevel.name,
						textAlign: 'left',
						handler: function () {
							SDBP.MainTabPanel.openTab({ xtype: 'sdbpBaselineBudgetBrowseTab' });
						}
					}
				]
			}

		},
		{
			xtype: 'button',
			text: SDBP.i18n.text.component.main.MainNavigationBar.button.BUDGET_ANALYSIS_LIST,
			menu: {
				xtype: 'vwgMenu',
				items: [
					{
						text: SDBP.i18n.text.component.main.MainNavigationBar.BUTTON,
						permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewPromoteActionAnalysisAccordingToActionsPermissionLevel.name,
						textAlign: 'left',
						handler: function () {
							SDBP.MainTabPanel.openPromoteActionAnalysisBrowseTab(SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.PROMOTE_ACTION.name);
						}
					},
					{
						text: SDBP.i18n.text.component.main.MainNavigationBar.BUTTON1,
						permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewPromoteActionAnalysisAccordingToCarModelsPermissionLevel.name,
						textAlign: 'left',
						handler: function () {
							SDBP.MainTabPanel.openPromoteActionAnalysisBrowseTab(SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.CAR_MODEL.name);
						}
					},
					{
						text: SDBP.i18n.text.component.main.MainNavigationBar.button.BUDGET_ANALYSIS__OVERALL_OVERVIEW,
						permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewPromoteActionAnalysisOverallOverviewPermissionLevel.name,
						textAlign: 'left',
						handler: function () {
							SDBP.MainTabPanel.openPromoteActionAnalysisBrowseTab(SDBP.EnumMetadata.planning.monetary.action.analysis.PromoteActionAnalysisType.constants.OVERALL_OVERVIEW.name);
						}
					},
					{
						text: SDBP.i18n.text.component.main.MainNavigationBar.BUTTON2,
						permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewBudgetAnalysisListPermissionLevel.name,
						textAlign: 'left',
						handler: function () {
							//TODO 2023-03-28 PDA - for now it opens the BudgetAnalysisBrowseTab - obsolete
							SDBP.MainTabPanel.openTab({ xtype: 'sdbpBudgetAnalysisBrowseTab' });
						}
					}
				]
			}

		},
		{
			xtype: 'button',
			text: SDBP.i18n.text.component.main.MainNavigationBar.button.PLANNING_PARAMETER_MANAGEMENT,
			menu: {
				xtype: 'vwgMenu',
				items: [
					{
						text: SDBP.i18n.text.component.main.MainNavigationBar.button.VOLUME_PLANNING_DATA,
						permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewVolumePlanningDataPermissionLevel.name,
						handler: function () {
							SDBP.MainTabPanel.openTab({ xtype: 'sdbpPlanningTab' });
						}
					},
					{
						text: SDBP.i18n.text.component.main.MainNavigationBar.button.CAR_LIST,
						permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCarListPermissionLevel.name,
						handler: function () {
							SDBP.MainTabPanel.openCarBrowseTab();
						}
					}
				]
			}
		},
		'-',
		{
			xtype: 'button',
			text: SDBP.i18n.text.component.main.MainNavigationBar.button.BASE_DATA,
			menu: {
				xtype: 'vwgMenu',
				items: [
					{
						text: SDBP.i18n.text.component.main.MainNavigationBar.button.PLANNING_PARAMETER_MANAGEMENT1,
						permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewPlanningParameterManagementPermissionLevel.name,
						handler: function () {
							SDBP.MainTabPanel.openTab({ xtype: 'sdbpPlanningParameterTab' });
						}
					},
					{
						text: SDBP.i18n.text.component.main.MainNavigationBar.button.TEXT_BLOCK,
						permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewTocTextBlockListPermissionLevel.name,
						handler: function () {
							SDBP.MainTabPanel.openTab({ xtype: 'sdbpTextBlockBrowseTab' });
						}
					},
					{
						text: SDBP.i18n.text.component.main.main_navigation_bar.BUTTON,
						permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCarModelListPermissionLevel.name,
						handler: function () {
							SDBP.MainTabPanel.openTab({ xtype: 'sdbpCarModelBrowseGrid' });
						}
					},
					{
						text: SDBP.i18n.text.component.main.main_navigation_bar.BUTTON1,
						permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCarModelSetListPermissionLevel.name,
						handler: function () {
							SDBP.MainTabPanel.openTab({ xtype: 'sdbpCarModelSetBrowseGrid' });
						}
					},
					{
						text: SDBP.i18n.text.component.main.main_navigation_bar.BUTTON2,
						permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewCustomerCategoryStructureListPermissionLevel.name,
						handler: function () {
							SDBP.MainTabPanel.openTab({ xtype: 'sdbpCustomerCategoryStructureBrowseTab' });
						}
					}
				]
			}
		},
		'-',
		{
			xtype: 'button',
			text: SDBP.i18n.text.component.main.MainNavigationBar.button.ADMIN,
			menu: {
				xtype: 'vwgMenu',
				items: [
					{
						text: SDBP.i18n.text.component.main.MainNavigationBar.button.QUARTZ_JOBS,
						permissionName: SDBP.modelGen.session.UserActionPermissionsOTOModel.metadata.viewQuartzJobListPermissionLevel.name,
						handler: function () {
							SDBP.MainTabPanel.openTab({
								xtype: 'bcqrzQuartzJobBrowseTab',
								viewModel: {
									data: {
										controllerUrl: 'admin'
									}
								}
							});
						}
					}
				]
			}
		}
	]
});