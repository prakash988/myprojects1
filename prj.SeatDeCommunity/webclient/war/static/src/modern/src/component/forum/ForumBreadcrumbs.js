/**
 * Forum breadcrumbs component.
 *
 * @toolkit modern
 * @author petr.darbujen
 * @since 17.01.2019
 */
Ext.define('SDSC.component.forum.ForumBreadcrumbs', {
	extend: 'Ext.Component',
	alias: 'widget.sdscForumBreadcrumbs',

	uses: [
		'BC.utils.LinkUtils',
		'SDSC.modelGen.community.forum.ForumCategoryInfoOTOModel',
		'SDSC.modelGen.community.forum.ForumInfoOTOModel',
		'SDSC.modelGen.community.forum.ForumTopicInfoOTOModel'
	],

	config: {
		/**
		 * @cfg {String/SDSC.model.community.forum.ForumInfoModel} forum
		 */
		forum: undefined,
		/**
		 * @cfg {String/SDSC.model.community.forum.ForumCategoryInfoModel} category
		 */
		category: undefined,
		/**
		 * @cfg {String} topic
		 */
		topic: undefined
	},

	html: '> ...',

	hasCategory: false,
	hasTopic: false,


	constructor: function (cfg) {
		var bind = cfg.bind;
		this.hasCategory = cfg.category || bind && !!bind.category;
		this.hasTopic = cfg.topic || bind && !!bind.topic;
		this.callParent(arguments);
	},

	updateForum: function (forum) {
		this.updateLinks(forum, this.getCategory(), this.getTopic());
	},
	updateCategory: function (category) {
		this.updateLinks(this.getForum(), category, this.getTopic());
	},
	updateTopic: function (topic) {
		this.updateLinks(this.getForum(), this.getCategory(), topic);
	},

	updateLinks: function (forum, category, topic) {
		var html = '> ',
			// There is issue with links containing encoded characters (umlaut)
			decodeSpecialChars = function (text) {
				var txt = document.createElement("textarea");
				txt.innerHTML = text;
				return txt.value;
			};

		if (forum && (!this.hasCategory || category) && (!this.hasTopic || topic)) {

			html += forum.isModel ?
				BC.utils.LinkUtils.generateLink(
					forum.get(SDSC.modelGen.community.forum.ForumInfoOTOModel.metadata.forumName.name),
					this.lookupController().redirectTo.bind(null, forum)) :
				forum;

			if (category) {
				html += ' > ';
				html += category.isModel ?
					BC.utils.LinkUtils.generateLink(
						category.get(SDSC.modelGen.community.forum.ForumCategoryInfoOTOModel.metadata.forumCategoryName.name),
						this.lookupController().redirectTo.bind(null, category)) :
					category;
			}

			if (topic) {
				html += ' > ';
				html += topic.isModel ?
					BC.utils.LinkUtils.generateLink(
						decodeSpecialChars(topic.get(SDSC.modelGen.community.forum.ForumTopicInfoOTOModel.metadata.forumTopicName.name)),
						this.lookupController().redirectTo.bind(null, topic)) :
					topic;
			}

			this.setHtml(html);
		}
	}

});