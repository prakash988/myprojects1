/**
 * CustomerPersonInterestSubTabController
 *
 * @author Sreeraj Rajappan
 * @since 31-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonInterestSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerPersonInterestSubTabController',

	requires: [
		'BC.component.form.CheckBox',
		'BC.utils.BehaviorUtils',
		'Ext.form.CheckboxGroup'
	],

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			customerInterestGroupContainer = v.lookupReference('customerInterestGroupContainer'),
			/**
			 * @type {PSAFS.customer.CustomerPersonDetailOTO} dialogRecord
			 */
			dialogRecord = vm.get('dialogRecord'),
			checkBoxItems = [];

		var customerPersonInterestGroupList = dialogRecord.customerPersonInterestGroupList,
			len = Ext.isArray(customerPersonInterestGroupList) ? customerPersonInterestGroupList.length : 0;

		customerInterestGroupContainer.removeAll();
		for (var i = 0; i < len; i++) {
			/**
			 * @type {PSAFS.customer.CustomerPersonInterestGroupOTO} customerPersonInterestGroup
			 */
			var customerPersonInterestGroup = customerPersonInterestGroupList[i];

			var customerPersonInterestList = customerPersonInterestGroup.customerPersonInterestList;

			for (var j = 0; j < customerPersonInterestList.length; j++) {
				/**
				 * @type {PSAFS.customer.CustomerPersonInterestOTO} customerPersonInterest
				 */
				var customerPersonInterest = customerPersonInterestList[j];

				var itemDefinition = {
					xtype: 'bcCheckBox',
					hideEmptyLabel: false,
					boxLabel: customerPersonInterest.interestName,
					inputValue: customerPersonInterest.customerPersonInterestId,
					checked: customerPersonInterest.selected,
					disabled: true,
					listeners: {
						change: 'interestCheck'
					},
					bind: {
						disabled: '{checkBoxesDisabled}'
					}
				};

				checkBoxItems.push(itemDefinition);
			}

			var checkBoxGroup = {
				xtype: 'checkboxgroup',
				fieldLabel: customerPersonInterestGroup.groupName,
				columns: 1,
				vertical: true,
				items: checkBoxItems
			};
			checkBoxItems = [];
			customerInterestGroupContainer.add(checkBoxGroup);
		}
	},

	interestCheck: function (c, checked) {

		var me = this,
			vm = me.getViewModel(),
			interestList = vm.get('customerInterestList'),
			index = interestList.indexOf(c.inputValue);

		if (index === -1 && checked) {
			interestList.push(c.inputValue);
		}
		else if (index !== -1 && !checked) {
			interestList.splice(index, 1)
		}

		vm.set('customerInterestList', interestList);
	}
});