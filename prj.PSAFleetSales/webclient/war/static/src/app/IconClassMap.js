/**
 * IconClassMap
 *
 * @author Sreeraj Rajappan
 * @since 04-12-2017
 */
Ext.define('PSAFS.IconClassMap', {

	requires: [
		'BC.i18n'
	],

	singleton: true,

	BCnContactTrafficLight: {
		iconClassType: 'image',
		items: {
			"CLOSED": { "iconClass": "grid-icon icon-boolean-column-closed" },
			"GREEN": { "iconClass": "grid-icon icon-boolean-column-green" },
			"YELLOW": { "iconClass": "grid-icon icon-boolean-column-yellow" },
			"RED": { "iconClass": "grid-icon icon-boolean-column-red" },
			"PLANNED": { "iconClass": "grid-icon icon-boolean-column-planned" }
		}
	},

	BCnContactState: {
		iconClassType: 'image',
		items: {
			"CLOSED": { "iconClass": "fa fa-circle icon-boolean-column-closed" },
			"GREEN": { "iconClass": "fa fa-circle icon-boolean-column-green" },
			"YELLOW": { "iconClass": "fa fa-circle icon-boolean-column-yellow" },
			"RED": { "iconClass": "fa fa-circle icon-boolean-column-red" },
			"PLANNED": { "iconClass": "fa fa-circle icon-boolean-column-planned" }
		}
	},

	Boolean: {
		iconClassType: 'font-awesome',
		items: {
			"true": {
				"iconClass": "fa icon-boolean-column-checked comboIcon",
				"tooltip": BC.i18n.text.common.item.trueText.TEXT
			},
			"false": {
				"iconClass": "fa icon-boolean-column-unchecked comboIcon",
				"tooltip": BC.i18n.text.common.item.falseText.TEXT
			}
		}
	},

	BCnCustomerContractState: {
		iconClassType: 'font-awesome',
		items: {
			APPLIED: {
				iconClass: 'fa fa-cog fa-lg gray'
			},
			RECOMMENDED: {
				iconClass: 'fa fa-cog fa-lg gray'
			},
			BACK_OFFICE_PROCESSING: {
				iconClass: 'fa fa-cog fa-lg gray'
			},
			SENT_TO_KAM: {
				iconClass: 'fa fa-cog fa-lg gray'
			},
			SENT_TO_CUSTOMER: {
				iconClass: 'fa fa-cog fa-lg gray'
			},
			RELEASED: {
				iconClass: 'fa fa-cog fa-lg gray'
			},
			ACTIVE: {
				iconClass: 'fa fa-check-circle fa-lg green'
			},
			EXPIRED: {
				iconClass: 'fa fa-check-circle fa-lg gray'
			},
			REFUSED: {
				iconClass: 'fa fa-times-circle fa-lg red'
			},
			CANCELED: {
				iconClass: 'fa fa-times-circle fa-lg red'
			}
		}
	}
});