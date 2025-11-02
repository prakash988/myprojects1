/**
 *  Override of BC.component.form.ComboBox with implemantation of UI changing based on user or mandant context
 *
 *  Unfortunately Ext does not define UI for combobox picker so it is necessary to set Css class instead
 *
 * @author adam.dressler
 * @since 22.11.2017
 */
Ext.define('PSAFS.overrides.ComboBox', {
	override: 'BC.component.form.ComboBox',

	config: {
		highlight: true
	},

	initComponent: function () {
		this.callParent(arguments);
		this.getHighlight();
		this.addCls('combobox-psa');

		if (this.getHighlight()) {
			this.addListener('expand', this.setPickerStyle)
		}
	},

	setPickerStyle: function () {
		var UI = 'combobox-picker-psa';

		if (!this.hasMandantCls) {
			this.hasMandantCls = true;
			this.getPicker().removeCls(UI);
			this.getPicker().addCls(UI);
		}
	},

	/**
	 * Object value is converted into appropriate model automatically and the value-hint is calculated
	 * @param {Ext.data.Model, Object, null} value
	 */
	setSelection: function (value) {

		if (value === null && this.selection && this.selection.getId() !== null) {
			this.rawValue = null;
			this.lastRecords = null;
			if (this.pickerSelectionModel) {
				this.pickerSelectionModel.deselectAll();
			}
		}

		if (this.autoLoadOnValue && (value === null || value.isModel) || Ext.isDefined(value = this.fixEmptyStoreData(value))) {
			this.callParent([value]);
		}

		if (this.getTooltipField()) {
			this.setTooltip(value && Ext.isObject(value)
				? value.isModel
					? value.get(this.getTooltipField())
					: value[this.getTooltipField()]
				: ''
			);
		}
	},
});