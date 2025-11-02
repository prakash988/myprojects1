/**
 * IconClassMap
 *
 * @author priyanka.khatawate
 * @since 08-04-2020
 */
Ext.define('SDBP.IconClassMap', {

	singleton: true,

	BCnPromoteActionApprovalState: {
		iconClassType: 'font-awesome',
		items: {
			//"PENDING": { "iconClass": 'fas fa-question-circle fa-lg gold' },
			"PENDING": { "iconClass": 'vwg-icon-question' },

			"APPROVED": { "iconClass": 'fas fa-check-circle fa-lg green' },
			"NOT_APPROVED": { "iconClass": 'fas fa-times-circle fa-lg red' }
		}
	},
	BCnTrafficLight: {
		iconClassType: 'font-awesome',
		items: {
			"YELLOW": { "iconClass": 'fas fa-circle color-trafficlight-yellow' },
			"GREEN": { "iconClass": 'fas fa-circle color-trafficlight-green' },
			"RED": { "iconClass": 'fas fa-circle color-trafficlight-red' }
		}
	}


});