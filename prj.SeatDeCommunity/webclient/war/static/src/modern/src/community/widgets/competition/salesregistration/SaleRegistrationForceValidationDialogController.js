/**
 * SaleRegistrationForceValidationDialogController
 *
 * @author ilja.meleskevic
 * @since 03/04/2024
 */
Ext.define('SDSC.community.widgets.competition.salesregistration.SaleRegistrationForceValidationDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSaleRegistrationForceValidationDialogController',

	requires: [
		'BC.field.Checkbox',
		'BC.field.TextArea',
		'BC.utils.RequestUtils',
		'Ext.data.validator.NotNull',
		'Ext.form.FieldSet',
		'Ext.layout.VBox'
	],

	onShow: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setMasked(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'salesRegistration/readSaleRegistrationForceValidationData.json',
				tContext: vm.get('tContext'),
				params: {
					saleRegistrationId: vm.get('saleRegistrationId')
				}
			})
			.then(function (result) {
				/** @type {SDSC.sales.SaleRegistrationForceValidationDataOTO} */
				const data = result.data;
				if (result.success && data) {
					v.setMaxHeight(window.innerHeight - 60);
					vm.set('saleRegistrationForceValidationDataModificationPermissionLevel', data.saleRegistrationForceValidationDataModificationPermissionLevel);
					me.processForceValidationList(data);
				}
				v.setMasked(false);
			})
			.done();
	},

	getTextAreaById: function (competitionId) {
		return this.getView().down("bcTextArea[competitionId=" + competitionId + "]");
	},

	getCheckboxById: function (competitionId) {
		return this.getView().down("bcCheckBox[competitionId=" + competitionId + "]");
	},

	/**
	 * @param {SDSC.sales.SaleRegistrationForceValidationDataOTO}  data
	 */
	processForceValidationList: function (data) {
		const me = this,
			v = me.getView(),
			/** @type {SDSC.sales.SaleRegistrationForceValidationItemITO[]} */
			saleForceValidationList = data.saleForceValidationList,
			forceValidationItemList = [];

		/**
		 * @param {BC.field.Checkbox} checkbox The checkbox component.
		 * @param {boolean} newValue The new value of the checkbox.
		 */
		function onCheckboxChange(checkbox, newValue) {
			/** @type {Ext.Component} */
			const textArea = me.getTextAreaById(checkbox.competitionId);

			if (textArea) {
				textArea.setHidden(!newValue);
				if (newValue) {
					textArea.focus();
				}
			}
		}

		function onCheckboxPainted(checkbox) {
			/** @type {Ext.Component} */
			const textArea = me.getTextAreaById(checkbox.competitionId);
			if (!Ext.isEmpty(textArea.getValue())) {
				textArea.setHidden(false);
			}
		}

		/** @type {SDSC.sales.SaleRegistrationForceValidationItemOTO} */
		saleForceValidationList.forEach((forceValidationItem) => {

			forceValidationItemList.push(
				{
					xtype: 'fieldset',
					competitionId: forceValidationItem.competitionId,
					cls: 'default-margin-lrb',
					layout: {
						type: 'vbox'
					},

					items: [
						{
							xtype: 'bcCheckBox',
							isFormField: true,
							boxLabel: forceValidationItem.competitionName,
							competitionId: forceValidationItem.competitionId,
							checked: forceValidationItem.forceValidation,
							value: forceValidationItem.forceValidation,
							permissionLevel: forceValidationItem.saleRegistrationForceValidationItemModificationPermissionLevel,
							listeners: {
								change: onCheckboxChange,
								painted: onCheckboxPainted
							}
						},
						{
							xtype: 'bcTextArea',
							isFormField: true,
							margin: '10 0 0 0',
							value: forceValidationItem.description,
							competitionId: forceValidationItem.competitionId,
							height: 40,
							editing: true,
							labelAlign: 'left',
							labelWidth: 120,
							cls: 'highlight-enabled text-area-padding',
							label: SDSC.i18n.text.BEMERKUNG,
							required: false,
							hidden: true,
						}
					]
				}
			)
		})
		v.lookupReference('forceValidationItemsContainer').add(forceValidationItemList);
	},

	onSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		/** @type {SDSC.sales.SaleRegistrationForceValidationDataITO}*/
		const params = {
			saleRegistrationId: vm.get('saleRegistrationId'),
			saleForceValidationList: me.getSaleForceValidationList()
		}

		v.setMasked(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'salesRegistration/modifySaleRegistrationForceValidationData.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					v.fireEvent('dataChanged');
					v.destroy();
				} else {
					v.setMasked(false);
				}
			})
			.done();
	},

	getSaleForceValidationList: function () {
		const me = this,
			formValues = [],
			fieldsetArray = Ext.ComponentQuery.query('fieldset');

		/**
		 * @type {BC.field.TextArea || BC.field.Checkbox}
		 */
		fieldsetArray.forEach((fieldsetItem) => {
			const competitionId = fieldsetItem.competitionId,
				forceValidation = me.getCheckboxById(fieldsetItem.competitionId).isChecked(),
				description = forceValidation
					? me.getTextAreaById(fieldsetItem.competitionId).getValue()
					: null;

			const fieldsetItemValues = {
				competitionId: competitionId,
				description: description,
				forceValidation: forceValidation
			};
			formValues.push(fieldsetItemValues);
		});
		return formValues;
	},

	onCancel: function () {
		const v = this.getView();
		v.destroy();
	},

});