/**
 * IconClassMap
 *
 * @author Sreeraj Rajappan
 * @since 04-12-2017
 */
Ext.define('PSAFS.IconClassMap', {

	requires: [
		'BC.i18n',
		'PSAFS.i18n'
	],

	singleton: true,

	BCnExternalSystemExportType: {
		iconClassType: 'image',
		items: {
			"RECLID": { "iconClass": "fa fa-window-maximize" },
			"IFDB": { "iconClass": "fa fa-window-restore" }
		}
	},

	BCnFinancialApprovalAuthorizationState: {
		iconClassType: 'image',
		items: {
			"NONE": { "iconClass": "far fa-circle icon-approval-state-none gray" },
			"PENDING": { "iconClass": "fa fa-question-circle icon-approval-state-pending gray" },
			"EXPIRED": { "iconClass": "fa fa-minus-circle icon-approval-state-expired gray" },
			"ACCEPTED": { "iconClass": "fa fa-check-circle icon-approval-state-accepted green" },
			"REFUSED": { "iconClass": "fa fa-times-circle icon-approval-state-refused red" }
		}
	},

	BCnCustomerPaymentTermApprovalAuthorizationState: {
		iconClassType: 'font-awesome',
		items: {
			"NONE": { "iconClass": "far fa-circle icon-approval-state-none gray" },
			"PENDING": { "iconClass": "fa fa-question-circle icon-approval-state-pending black" },
			"EXPIRED": { "iconClass": "fa fa-minus-circle icon-approval-state-expired red" },
			"ACCEPTED": { "iconClass": "fa fa-check-circle icon-approval-state-accepted green" },
			"REFUSED": { "iconClass": "fa fa-times-circle icon-approval-state-refused red" }
		}
	},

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
	},

	BCnDataOriginType: {
		iconClassType: 'font-awesome',
		items: {
			'APPLICATION': {
				"iconClass": "fas fa-feather",
				"tooltip": PSAFS.i18n.text.IconClassMap.dataorigintype.APPLICATION
			},
			'MIGRATION_ACTIVE_DATA': {
				"iconClass": "fas fa-exchange-alt",
				"tooltip": PSAFS.i18n.text.IconClassMap.dataorigintype.MIGRATIONACTIVEDATA
			},
			'MIGRATION_HISTORICAL_DATA': {
				"iconClass": "fa fa-history",
				"tooltip": PSAFS.i18n.text.IconClassMap.dataorigintype.MIGRATIONHISTORICALDATA
			}
		}
	},

	mandantCode: {
		iconClassType: 'image',
		items: {
			"P": { "iconClass": "psafs-logo-icon-P" },
			"C": { "iconClass": "psafs-logo-icon-C" },
			"D": { "iconClass": "psafs-logo-icon-D" },
			"O": { "iconClass": "psafs-logo-icon-O" },
			"V": { "iconClass": "psafs-logo-icon-V" }
		}
	},

	marketCode: {
		iconClassType: 'image',
		items: {
			"DE": { "iconClass": "psafs-flag-icon-DE-large" },
			"ENG": { "iconClass": "psafs-flag-icon-GB-large" },
			"IT": { "iconClass": "psafs-flag-icon-IT-large" },
			"FR": { "iconClass": "psafs-flag-icon-FR-large" },
			"ES": { "iconClass": "psafs-flag-icon-ES-large" },
			"PT": { "iconClass": "psafs-flag-icon-PT-large" },
			"BE": { "iconClass": "psafs-flag-icon-BE-large" },
			"NL": { "iconClass": "psafs-flag-icon-NL-large" },
			"PL": { "iconClass": "psafs-flag-icon-PL-large" },
			"AT": { "iconClass": "psafs-flag-icon-AT-large" },
			"UA": { "iconClass": "psafs-flag-icon-UA-large" }
		}
	}
});
