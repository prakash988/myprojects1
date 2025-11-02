/**
 * KundePortlet Controller
 *
 * @author Sreeraj Rajappan
 * @since 02-11-2017
 */
Ext.define('PSAFS.view.dashboard.CustomerPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerPortletController',

	requires: [
		'BC.utils.LinkUtils',
		'PSAFS.EnumMetadata'
	],

	uses: [
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'PSAFS.view.main.MainTabPanel'
	],

	onRender: function () {
		this.onRefresh();
	},

	onDirectCareChange: function (checkBox, newVal) {
		var vm = this.getViewModel();

		if (vm.get('firstInit')) {
			vm.set('firstInit', false);
		} else {
			this.onRefresh(newVal);
		}
	},

	onRefresh: function (newVal) {
		var view = this.getView(),
			vm = this.getViewModel(),
			direct = Ext.isBoolean(newVal) ? newVal : vm.get('onlyDirectCustomerCare'),
			fieldContainer = view.down('fieldcontainer'),
			params;

		view.setLoading(true);

		params = {
			salesAreaResponsibleUserId: vm.get('salesAreaResponsibleUserId'),
			onlyDirectCustomerCare: direct || false,
			useDefault: vm.get('defaultView'),
			mandantContext: BC.User.mandantContext
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerPortletData.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: BC.User.mandantContext
				}
			})
			.then(function (result) {
					/**
					 * @type {PSAFS.customer.CustomerOverviewOTO} data
					 */
					var data = result.data;

					if (result.success && data) {
						var customerClassificationOverviewList = data.customerClassificationOverviewList,
							len = customerClassificationOverviewList.length,
							items = [],
							item;

						fieldContainer.removeAll();

						for (var i = 0; i < len; i++) {
							if (BC.utils.BehaviorUtils.isEnabled(customerClassificationOverviewList[i].viewCustomerOverviewItemPermissionLevel)) {
								item = {
									fieldLabel: customerClassificationOverviewList[i].customerClassificationName,
									value: customerClassificationOverviewList[i],
									renderer: 'displayRenderer'
								};

								items.push(item);
							}
						}

						fieldContainer.add(items);
						vm.set('customerPortletData', data);
						vm.set('onlyDirectCustomerCare', data.onlyDirectCustomerCare);
						vm.set('defaultView', false);

						vm.notify();
					}
				}
			).always(view.setLoading.bind(view, false))
			.done();
	},

	onButtonClick: function () {
		var browseGridConfig = {},
			direct = this.getViewModel().get('onlyDirectCustomerCare'),
			userSelection = this.getViewModel().get('customerPortletData.salesAreaResponsibleUser');

		if (userSelection && userSelection.id) {
			browseGridConfig.salesAreaResponsibleUserName = userSelection.text;
		}

		browseGridConfig.gridConfigCode = PSAFS.EnumMetadata.grid.CustomerGridViewType.constants.CUSTOMERS.name;
		browseGridConfig.onlyDirectCustomerCare = direct;

		var params = {
				viewModel: {
					data: {
						mandantContext: BC.User.mandantContext,
						gridConfig: browseGridConfig
					}
				}
			},
			customerDetailsTabConfig = Ext.apply(params, this.getView().getCustomerDetailsTabConfig());

		PSAFS.MainTabPanel.openTab(customerDetailsTabConfig);
	},

	displayRenderer: function (value) {
		if (Ext.isDefined(value)) {
			var me = this,
				vm = me.getViewModel(),
				userSelection = vm.get('customerPortletData.salesAreaResponsibleUser'),
				direct = vm.get('onlyDirectCustomerCare'),
				selectedUser,
				label = Ext.isObject(value) ? value.customerCount : value;

			direct = direct || false;

			if (userSelection && userSelection.id) {
				selectedUser = userSelection.text || (userSelection.get ? userSelection.get(BC.modelGen.KeyValueOTOModel.metadata.text.name) : null);
			}

			var detailTab = this.getView().getCustomerDetailsTabConfig(),
				browseGridConfig = {};

			browseGridConfig.gridConfigCode = value.customerGridViewType || PSAFS.EnumMetadata.grid.CustomerGridViewType.constants.CUSTOMERS.name;
			browseGridConfig.onlyDirectCustomerCare = direct;
			browseGridConfig.salesAreaResponsibleUserName = selectedUser;
			browseGridConfig.customerClassificationName = value.customerClassificationName;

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
	},

	onSalesAreaResponsibleUserSelect: function (c, newVal) {
		var vm = this.getViewModel(),
			oldId = vm.get('salesAreaResponsibleUserId'),
			newId = newVal ? newVal.getId() : null;

		if (oldId !== newId) {
			vm.set('salesAreaResponsibleUserId', newVal ? newVal.getId() : null);

			if (!vm.get('firstInit')) {
				this.onRefresh();
			}
		}
	}
});