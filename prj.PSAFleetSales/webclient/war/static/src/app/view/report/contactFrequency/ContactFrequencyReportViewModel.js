/**
 * Customer Contact frequency report dialog viewModel
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.contactFrequency.ContactFrequencyReportViewModel', {
		extend: 'Ext.app.ViewModel',
		alias: 'viewmodel.psafsContactFrequencyReportViewModel',

		requires: [
			'BC.store.KeyValueStore',
			'BC.store.PrimitiveValueStore',
			'Ext.data.proxy.Memory',
			'PSAFS.EnumMetadata',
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

			evaluationYearStore: {
				type: 'bcPrimitiveValueStore',
				proxy: 'memory',
				data: function () {
					var currentYear = new Date().getFullYear();
					var years = [];
					var y = 2012;
					while (y <= currentYear) {
						years.push({ id: y, text: y });
						y++;
					}

					return years
				}()
			},

			classificationStore: {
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

		formulas: {
			comboDisabled: {
				bind: {
					record: '{contactSelection}'
				},
				get: function (data) {
					return data.record && data.record.get('id') === PSAFS.EnumMetadata.contact.ContactTargetType.constants.DEALER.name
				}
			}
		},
		data: {
			contactFrequencyRecord: {},
			contactSelection: null
		}
	}
);