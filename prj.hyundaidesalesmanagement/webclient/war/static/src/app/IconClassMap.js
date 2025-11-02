/**
 * IconClassMap
 *
 * @author Sreeraj Rajappan
 * @since 04-12-2017
 */
Ext.define('HDSM.IconClassMap', {

	requires: [
		'BC.i18n',
		'BC.i18n.Localizator'
	],

	singleton: true,

	Boolean: {
		iconClassType: 'font-awesome',
		items: {
			"true": {
				"iconClass": "fa icon-boolean-column-checked comboIcon",
				"tooltip": HDSM.i18n.text.text.common.field.label.TRUE_TEXT
			},
			"false": {
				"iconClass": "fa icon-boolean-column-unchecked comboIcon",
				"tooltip": HDSM.i18n.text.text.common.field.label.FALSE_TEXT
			}
		}
	},

	BCnTrueFalseUndefined: {
		iconClassType: 'image',
		items: {
			"TRUE": { "iconClass": "icon-boolean-true" },
			"FALSE": { "iconClass": "icon-boolean-false" },
			"UNDEFINED": { "iconClass": "icon-boolean-null" }
		}
	}
});
