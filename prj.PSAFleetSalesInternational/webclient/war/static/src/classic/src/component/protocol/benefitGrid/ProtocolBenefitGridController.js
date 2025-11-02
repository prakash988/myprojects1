/**
 * Protocol Benefit Grid Controller
 *
 * @author petr.darbujan
 * @since 06.01.2023
 */
Ext.define('PSAFS.component.protocol.benefitGrid.ProtocolBenefitGridController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolBenefitGridController',

	requires: [
		'PSAFS.modelGen.protocol.base.ProtocolBenefitOTOModel'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'PSAFS.component.protocol.benefitGrid.ProtocolBenefitDialog'
	],

	/**
	 * @return {PSAFS.component.protocol.benefitGrid.ProtocolBenefitDialog}
	 */
	getProtocolBenefitDialog: function () {
		if (!this.$ProtocolBenefitDialog) {

			this.$ProtocolBenefitDialog = this.getView().add({
				xtype: 'psafsProtocolBenefitDialog',
				benefitGrid: this.lookupReference('benefitList')
			});
		}
		return this.$ProtocolBenefitDialog;
	},

	onBenefitDetail: function () {
		if (this.getViewModel().get('mode') !== BC.utils.BehaviorUtils.modes.view &&
		BC.utils.BehaviorUtils.isEnabled(this.getViewModel().get('benefitListPermissionLevel'))) {
			const dlg = this.getProtocolBenefitDialog(),
				selectedBenefitRecord = this.getViewModel().get('selectedBenefitRecord');

			dlg.setBenefitRecord(selectedBenefitRecord);
			dlg.show();
		}
	},

	onBenefitAdd: function () {
		const dlg = this.getProtocolBenefitDialog();
		dlg.getForm().reset();
		dlg.setBenefitRecord(null);
		dlg.show();
	},

	onBenefitRemove: function () {
		const selectedBenefitRecord = this.getViewModel().get('selectedBenefitRecord'),
			benefitListStore = this.getStore('benefitListStore');

		if (selectedBenefitRecord) {
			benefitListStore.remove(selectedBenefitRecord);
			this.getViewModel().set('selectedBenefitRecord', null);
			this.publishBenefitList(benefitListStore);
		}
	},

	onBenefitDialogSave: function (btn) {
		const form = btn.up('bcFormPanel');

		if (form.isValid()) {
			const benefitField = form.down('bcComboBox'),
				benefitListStore = this.getView().getStore();
			let dialogBenefitRecord = benefitField.getSelection(),
				selectedBenefitRecord = this.getView().getSelection(),
				dialogBenefitName = benefitField.getRawValue();

			if (Ext.isArray(dialogBenefitRecord)) {
				dialogBenefitRecord = (dialogBenefitRecord.length === 1)
					? dialogBenefitRecord[0]
					: null;
			}
			if (Ext.isArray(selectedBenefitRecord)) {
				selectedBenefitRecord = (selectedBenefitRecord.length === 1)
					? selectedBenefitRecord[0]
					: null;
			}

			const data = (dialogBenefitRecord)
				? dialogBenefitRecord.getData()
				: {};
			data.description = form.down('bcTextArea').getValue();
			data.benefitName = dialogBenefitName;
			delete data.benefitId;

			if (dialogBenefitRecord && selectedBenefitRecord && dialogBenefitRecord.getId() === selectedBenefitRecord.getId()) {

				if (dialogBenefitRecord.get('benefitName') === dialogBenefitName) {
					selectedBenefitRecord.set(data);
				} else {
					if (Ext.isNumber(dialogBenefitRecord.getId())) {
						let resolved = false;
						for (let i = 0; i < benefitListStore.count(); i++) {
							if (benefitListStore.getAt(i).get('benefitName') === dialogBenefitName) {
								benefitListStore.getAt(i).set(data);
								if (benefitListStore.getAt(i).getId() !== selectedBenefitRecord.getId()) {
									benefitListStore.remove(selectedBenefitRecord);
								}
								resolved = true;
								break;
							}
						}
						if (!resolved) {
							selectedBenefitRecord.set(data);
						}
					} else {
						benefitListStore.remove(selectedBenefitRecord);
						const newRecord = Ext.create(benefitListStore.getModel());
						newRecord.set(data);
						benefitListStore.insert(0, newRecord);
					}
				}


			} else {
				const record = dialogBenefitRecord
					? benefitListStore.getById(dialogBenefitRecord.getId())
					: null;
				if (record) {
					record.set(data);
				} else {
					if (dialogBenefitRecord) {
						dialogBenefitRecord.set(data);
						benefitListStore.insert(0, dialogBenefitRecord);
						if (Ext.isNumber(dialogBenefitRecord.getId())) {
							benefitField.getStore().remove(dialogBenefitRecord);
						}
						if (selectedBenefitRecord){
							benefitListStore.remove(selectedBenefitRecord);
						}
					} else {
						let resolved = false;
						for (let i = 0; i < benefitListStore.count(); i++) {
							if (benefitListStore.getAt(i).get('benefitName') === data.benefitName) {
								benefitListStore.getAt(i).set(data);
								resolved = true;
								break;
							}
						}
						if (!resolved) {
							if (selectedBenefitRecord){
								benefitListStore.remove(selectedBenefitRecord);
							}
							const newRecord = Ext.create(benefitListStore.getModel());
							newRecord.set(data);
							benefitListStore.insert(0, newRecord);

						}
					}
				}
			}
			this.publishBenefitList(benefitListStore);
			this.onButtonClose(btn);
		}
	},

	publishBenefitList: function (benefitListStore) {
		const v = this.getView();
		v.benefitList = [];
		for (let i = 0; i < benefitListStore.count(); i++) {
			v.benefitList.push(Ext.clone(benefitListStore.getAt(i).getData()));
		}
		v.publishState('benefitList', v.benefitList);
	},

	/**
	 * @param {Ext.button.Button} button
	 */
	onButtonClose: function (button) {
		const store = this.getStore('benefitComboStore')

		for (let i = 0; i < store.count(); i++) {
			if (store.getAt(i).getId() < 0) {
				store.remove(store.getAt(i));
			}
		}
		const dialog = button.up('bcFormDialogWindow');
		dialog.down('bcComboBox').setAllowBlank(true);
		dialog.down('bcTextArea').setAllowBlank(true);
		dialog.hide();
	},

	onBenefitComboStoreResponse: function (reader, result) {
		const selection = this.getView().down('bcComboBox').getSelection();
		if (result && result.data && selection && Ext.isNumber(selection.getId())) {
			result.data.push(selection.getData());
		}

	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model/Ext.data.Model[]} record
	 */
	onBenefitComboBoxSelect: function (combo, record) {
		if (record && Ext.isString(record.getId())) {
			combo.up('bcFormDialogWindow').down('bcTextArea').setValue(record.get(PSAFS.modelGen.protocol.base.ProtocolBenefitOTOModel.metadata.description.name));
		}
	},

	statics: {
		benefitListForSubmit: function (benefitList) {
			const r = [];
			if (benefitList) {
				for (let i = 0; i < benefitList.length; i++) {
					r[i] = Ext.clone(benefitList[i])
					if (Ext.isString(r[i].benefitId)) {
						r[i].benefitName = null;
					} else {
						r[i].benefitId = null;
					}
				}
			}
			return r;
		}
	}

});