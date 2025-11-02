/**
 * Contact portlet controller
 *
 * @author adam.dressler
 * @since 01.12.2017
 */
Ext.define('PSAFS.view.dashboard.ContactPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsContactPortletController',

	requires: [
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'PSAFS.EnumMetadata'
	],

	onRender: function () {
		this.onRefresh();
	},

	onRefresh: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			params;

		v.setLoading(true);

		params = {
			userId: vm.get('userId.id'),
			mandantContext: BC.User.mandantContext
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'contact/readContactPortletData.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: BC.User.mandantContext
				}
			})
			.then(function (result) {
					/** @type {PSAFS.dashboard.contact.ContactPortletDataOTO} data */
					var data = result.data;
					if (result.success && data) {
						vm.set('customerContactPortletData', data);
						vm.set('contactOverviewForOtherUsersPermissionLevel', data.contactOverviewForOtherUsersPermissionLevel);
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onButtonClick: function () {
		var me = this,
			params = {
				viewModel: {
					data: {
						mandantContext: BC.User.mandantContext,
						gridConfig: {
							gridConfigCode: PSAFS.EnumMetadata.grid.ContactGridViewType.constants.ALL.name,
							responsibleUserName: me.getViewModel().get('userId.text')
						}
					}
				}
			},
			customerDetailsTabConfig = Ext.apply(params, this.getView().getCustomerDetailsTabConfig());

		PSAFS.MainTabPanel.openTab(customerDetailsTabConfig);
	},

	onContactComboStoreSelection: function (combo, newValue) {
		this.onRefresh(newValue);
	},

	contactRenderer: function (value) {
		if (Ext.isDefined(value)) {
			var label = Ext.isObject(value) ? value.count : value,
				detailTab = this.getView().getCustomerDetailsTabConfig(),
				browseGridConfig = {
					gridConfigCode: value.gridConfigCode || PSAFS.EnumMetadata.grid.ContactGridViewType.constants.DEFAULT.name,
					responsibleUserName: this.getViewModel().get('userId.text')
				};

			return BC.utils.LinkUtils.generateLink(label, function () {
					PSAFS.view.main.MainTabPanel.openTab(
						Ext.apply({
							viewModel: {
								data: {
									gridConfig: browseGridConfig
								}
							}
						}, detailTab)
					);
				}, label
			);
		} else {
			return 0;
		}
	}
});