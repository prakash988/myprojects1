/**
 *
 * @author adam.dressler
 * @since 28.03.2019
 */
Ext.define('PSAFS.view.dashboard.CarBonusPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCarBonusPortletController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.ComponentConstants',
		'BC.utils.LinkUtils',
		'Ext.util.Format'
	],

	uses: [
		'PSAFS.view.main.MainTabPanel'
	],

	onButtonClick: function () {
		var params = {
				viewModel: {
					data: {
						mandantContext: BC.User.mandantContext,
						gridConfigCode: {
							gridConfigCode: PSAFS.EnumMetadata.grid.CarBonusApplicationGridViewType.constants.DEFAULT.name,
							dealerId: this.getViewModel().get('selectedDealer.id')
						}
					}
				}
			},
			carBonusDetailTabConfig = Ext.apply(params, this.getView().getCarBonusDetailTabConfig());

		PSAFS.MainTabPanel.openTab(carBonusDetailTabConfig);
	},

	onRefresh: function (dealer) {
		var me = this,
			v = this.getView(),
			vm = this.getViewModel(),
			params;

		var dealerId = dealer && dealer.getId(),
			lastDealerId = this.lastDealer && this.lastDealer.getId();

		if (dealerId && lastDealerId && dealerId === lastDealerId) {
			return
		}

		v.setLoading(true);

		params = {
			dealerId: dealer && dealer.getId(),
			mandantContext: BC.User.mandantContext
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'car/getCarBonusApplicationOverview.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: BC.User.mandantContext
				}
			})
			.then(function (result) {
					/** @type {PSAFS.car.CarBonusApplicationOverviewOTO} data */
					var data = result.data;
					if (result.success && data) {
						vm.set('carBonusPortletData', data);
						vm.set('selectedDealer', data.selectedDealer);
						vm.set('viewDealerPermissionLevel', data.viewDealerPermissionLevel);

						me.lastDealer = dealer;
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onRender: function () {
		this.onRefresh();
	},

	linkRenderer: function (value) {
		if (Ext.isDefined(value)) {
			var label = Ext.isObject(value) ? value.count : value,
				detailTab = this.getView().getCarBonusDetailTabConfig(),
				permissionLevel = value.viewCarBonusApplicationListPermissionLevel,
				browseGridConfig = {
					gridConfigCode: value.carBonusApplicationGridViewType || PSAFS.EnumMetadata.grid.CarBonusApplicationGridViewType.constants.DEFAULT.name,
					dealerId: this.getViewModel().get('selectedDealer.id')
				};

			label = Ext.util.Format.number(label, BC.utils.ComponentConstants.numberFormat.integer);

			if (permissionLevel === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				return BC.utils.LinkUtils.generateLink(label, function () {
						PSAFS.view.main.MainTabPanel.openTab(
							Ext.apply({
								viewModel: {
									data: {
										gridConfigCode: browseGridConfig
									}
								}
							}, detailTab)
						);
					}, label
				);
			} else {
				return label
			}

		} else {
			return 0;
		}
	},

	onDealerComboStoreSelection: function (combo, newValue) {
		combo.suspendEvent('select');
		this.onRefresh(newValue);
		combo.resumeEvent('select');
	}
});