/**
 * String combobox
 *
 * @author martin.princ
 * @since 2.11.2015
 */
Ext.define('HDSM.component.form.StringCombo', {
	extend: 'BC.component.form.ComboBox',
	alias: 'widget.hdsmStringCombo',

	requires: [
		'HDSM.modelGen.common.CommonString4ComboOTOModel'
	],

	valueField: HDSM.modelGen.common.CommonString4ComboOTOModel.metadata.text.name,
	displayField: HDSM.modelGen.common.CommonString4ComboOTOModel.metadata.text.name,

	initComponent: function () {

		const me = this;
		const bind = me.getBind();
		const store = me.store;

		// Do not overwrite a bound or already instantiated store
		if ((!bind || !bind.store) && (!store || !store.isStore)) {
			me.store = Ext.apply({
				type: 'bcStore',
				model: 'HDSM.modelGen.common.CommonString4ComboOTOModel'
			}, store);
		}
		me.callParent(arguments);
	}
});