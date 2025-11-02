/**
 * CustomerSelectionAssistantDialogController
 *
 * @author Sreeraj Rajappan
 * @since 27-02-2018
 */
Ext.define('PSAFS.view.selection.CustomerSelectionAssistantDialogController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerSelectionAssistantDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.CommonUtils',
		'Ext.container.Container',
		'Ext.form.Label',
		'Ext.layout.container.HBox',
		'PSAFS.IconClassMap'
	],

	onShow: function () {
		var dlg = this.getView(),
			customerSelectionCombo = dlg.lookupReference('customerSelectionCombo'),
			customerInterestTypeCombo = dlg.lookupReference('customerInterestTypeCombo');

		customerSelectionCombo.validate();
		customerInterestTypeCombo.validate();
	},

	onInterestTypeSelect: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			interestItemsHolder = v.lookupReference('interestItemsHolder'),
			selectedInterestType = vm.get('selectedInterestType'),
			customerInterestType = Ext.isObject(selectedInterestType) ? selectedInterestType.id : selectedInterestType,
			mandantContext = vm.get('mandantContext');

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readAvailableCustomerInterests.json',
				params: {
					customerInterestType: customerInterestType,
					mandantContext: mandantContext
				},
				context: {
					mandantContext: mandantContext
				}
			})
			.then(function (result) {
				var data = result.data;
				if (result.success && data) {

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

						var items = interestItemsHolder.items.items,
							interestItems = me.prepareInterestItems(data);

						if (items.length > 0) {
							interestItemsHolder.removeAll(false);
						}

						interestItemsHolder.add(interestItems);
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	prepareInterestItems: function (data) {
		var interestItems = [],
			maxLength = 0,
			map = {},
			groups = [];

		for (var i = 0; i < data.length; i++) {
			/**
			 *
			 * @type {BC.GroupedKeyValueOTO} interestItem
			 */
			var interestItem = data[i];

			var gName = interestItem.groupName;
			if (Ext.isEmpty(map[gName])) {
				map[gName] = [];
				groups.push(gName);
			}

			map[gName].push(interestItem);

			if (gName.length > maxLength) {
				maxLength = gName.length;
			}
		}

		var labelWidth = maxLength * 7;

		for (var j = 0; j < groups.length; j++) {

			var groupName = groups[j];
			var itemList = map[groupName];

			for (var k = 0; k < itemList.length; k++) {
				/**
				 *
				 * @type {BC.GroupedKeyValueOTO} customerInterest
				 */
				var customerInterest = itemList[k];

				var item = {
					xtype: 'bcBooleanCombo',
					width: labelWidth + 20 + 40,
					height: 24,
					editable: true,
					hideEmptyLabel: false,
					labelWidth: labelWidth + 15,
					addEmptyValue: true,
					iconMapper: PSAFS.IconClassMap,
					customerInterestId: customerInterest.id,
					getCustomerInterestId: function () {
						return this.customerInterestId;
					}
				};

				var label = {
					xtype: 'label',
					text: customerInterest.text,
					margin: '3 0 0 10'
				};

				var cntDefinition = {
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'left'
					},
					flex: 1,
					defaults: {
						height: 18
					},
					items: [item, label]
				};

				if (k === 0) {
					cntDefinition.margin = '15 0 0 0';
					item.fieldLabel = groupName;
				}
				else {
					cntDefinition.margin = '5 0 0 0';
				}

				interestItems.push(cntDefinition);
			}
		}
		return interestItems;
	},

	onDlgSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			interestItemsHolder = v.lookupReference('interestItemsHolder'),
			interestHolderItems = interestItemsHolder.items.items,
			selectedCustomer = vm.get('selectedCustomer'),
			customerSelectionId = Ext.isObject(selectedCustomer) ? selectedCustomer.id : selectedCustomer,
			mandantContext = vm.get('mandantContext'),
			params = {},
			customerInterestListForAdding = [],
			customerInterestListForRemoving = [];

		v.setLoading();

		for (var i = 0; i < interestHolderItems.length; i++) {
			var item = interestHolderItems[i],
				interestItem = item.items.items,
				selected = interestItem[0].getValue(),
				customerInterestId = interestItem[0].getCustomerInterestId();

			if (selected === true) {
				customerInterestListForAdding.push(customerInterestId);
			}
			else if (selected === false) {
				customerInterestListForRemoving.push(customerInterestId);
			}

		}

		params.customerInterestListForAdding = customerInterestListForAdding;
		params.customerInterestListForRemoving = customerInterestListForRemoving;
		params.customerSelectionId = customerSelectionId;
		params.mandantContext = mandantContext;

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/modifyCustomerInterestDataBySelection.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: mandantContext
				}
			})
			.then(function (result) {
				if (result.success) {

					interestItemsHolder.removeAll(false);
					v.hide();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onCancel: function () {
		var me = this,
			v = me.getView(),
			interestItemsHolder = v.lookupReference('interestItemsHolder');

		interestItemsHolder.removeAll(false);
		v.hide();
	}
});