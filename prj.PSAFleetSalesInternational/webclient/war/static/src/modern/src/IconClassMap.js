/**
 * IconClassMap
 *
 * @author Bretislav Kindl
 * @since 19-08-2022
 */
Ext.define('PSAFS.IconClassMap', {

	singleton: true,

	mandantCode: {
		iconClassType: 'image',
		items: {
			"P": { "iconClass": "psafs-logo-icon-P" },  //PEUGEOT
			"C": { "iconClass": "psafs-logo-icon-C" },  //CITROEN
			"D": { "iconClass": "psafs-logo-icon-D" },  // DS
			"O": { "iconClass": "psafs-logo-icon-O" },  // OPEL
			"V": { "iconClass": "psafs-logo-icon-V" },  // VAUXHALL

			//'PDA following maping is not correct
			"A": { "iconClass": "psafs-logo-icon-A" },    //ABARTH
			"AR": { "iconClass": "psafs-logo-icon-AR" },  //ALFA ROMEO
			"F": { "iconClass": "psafs-logo-icon-F" },    //FIAT
			"FP": { "iconClass": "psafs-logo-icon-FP" },  //FIAT PRO
			"J": { "iconClass": "psafs-logo-icon-J" },    //JEEP
			"L": { "iconClass": "psafs-logo-icon-L" },    //LANCIA
		}
	},

	marketCode: {
		iconClassType: 'image',
		items: {
			"DE": { "iconClass": "psafs-flag-icon-DE-large" },
			"ENG": { "iconClass": "psafs-flag-icon-EN-large" },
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
});
