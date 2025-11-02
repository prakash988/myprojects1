/**
 * Customer Contact frequency report dialog viewModel
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.customerContactFrequency.CustomerContactFrequencyReportDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerContactFrequencyReportDialogViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.store.KeyValueStore',
		'BC.store.PrimitiveValueStore',
		'Ext.data.proxy.Memory',
		'PSAFS.i18n'
	],

	stores: {
		kamStore: {
		    type: 'bcKeyValueStore',
			url: 'contact/readCustomerContactListReportUsers.json',
			proxy: {
				extraParams: {
					mandantContext: BC.User.mandantContext
				}
			},
			addEmptyValue: true,
			emptyValueText: PSAFS.i18n.text.common.text.ALL
        },
		operatorStore: {
			type: 'bcKeyValueStore',
			proxy: 'memory',
			data: [
				{
					id: BC.EnumMetadata.comparisonOperator.constants.GREATER_THAN.name,
					text: '>'
				},
				{
					id: BC.EnumMetadata.comparisonOperator.constants.GREATER_THAN_OR_EQUALS.name,
					text: '>='
				},
				{
					id: BC.EnumMetadata.comparisonOperator.constants.LESS_THAN.name,
					text: '<'
				},
				{
					id: BC.EnumMetadata.comparisonOperator.constants.LESS_THAN_OR_EQUALS.name,
					text: '<='
				},
				{
					id: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
					text: '='
				}
			]
		},
		evaluationYearStore: {
			type: 'bcPrimitiveValueStore',
			proxy: 'memory',
			data: function(){
				var currentYear = new Date().getFullYear();
				var years = [];
				var y = 2012;
				while (y <= currentYear) {
					years.push({id: y, text: y});
					y++;
				}

				return years
			}()
		},
		clasificationStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readCustomerClassificationList.json',
			proxy: {
				extraParams: {
					mandantContext: BC.User.mandantContext
				}
			},
			addEmptyValue: true,
			emptyValueText: PSAFS.i18n.text.common.text.ALL
		}
    },

    data: {
		customerContactFrequencyData: {}
	}
});