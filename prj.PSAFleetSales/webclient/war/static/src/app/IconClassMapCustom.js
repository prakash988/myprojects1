/**
 * IconClassMapCustom
 *
 * To use when we need custom icons other than usual Localized icon (example for BCnBoolean type icons lock/unlock)
 *
 * @author Sreeraj Rajappan
 * @since 03-10-2018
 */
Ext.define('PSAFS.IconClassMapCustom', {

	requires: [
		'BC.i18n'
	],

	singleton: true,

	Boolean: {
		iconClassType: 'font-awesome',
		items: {
			"true": {
				"iconClass": "fa fa-lock comboIcon",
				"tooltip": BC.i18n.text.common.item.trueText.TEXT
			},
			"false": {
				"iconClass": "fa fa-unlock comboIcon",
				"tooltip": BC.i18n.text.common.item.falseText.TEXT
			}
		}
	}
});