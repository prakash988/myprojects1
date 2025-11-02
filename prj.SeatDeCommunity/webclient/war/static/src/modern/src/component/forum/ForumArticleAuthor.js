/**
 * ForumArticleAuthor
 *
 * @author petr.darbujan
 * @since 01.02.2019
 */
Ext.define('SDSC.component.forum.ForumArticleAuthor', {
	extend: 'Ext.Component',
	alias: 'widget.sdscForumArticleAuthor',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'SDSC.i18n',
		'SDSC.modelGen.community.member.MemberInfoOTOModel'
	],

	config: {
		/**
		 * @cfg {SDSC.model.community.member.MemberInfoModel} forum
		 */
		memberInfo: null,
		/**
		 * @cfg {Date} createdAt
		 */
		createdAt: null
	},


	/**
	 * updater for {@link #memberInfo}
	 */
	updateMemberInfo: function () {
		this.calculateContent();
	},

	/**
	 * updater for {@link #createdAt}
	 */
	updateCreatedAt: function () {
		this.calculateContent();
	},

	calculateContent: function () {
		if (!this.getMemberInfo() || !this.getCreatedAt()) {
			return;
		}

		var m = SDSC.modelGen.community.member.MemberInfoOTOModel.metadata,
			displayName = this.getMemberInfo().get(SDSC.modelGen.community.member.MemberInfoOTOModel.metadata.displayName.name),
			r = SDSC.i18n.text.KEY17 + ' ';

		if (BC.utils.BehaviorUtils.isEnabled(this.getMemberInfo().get(m.memberViewingPermissionLevel.name))) {
			r += BC.utils.LinkUtils.generateLink(
				displayName,
				this.lookupController().redirectTo.bind(null, this.getMemberInfo()));
		} else {
			r += displayName;
		}

		r += ' ' + SDSC.i18n.text.KEY30 + ' ';
		r += BC.utils.DateUtils.formatDate(this.getCreatedAt(), BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds);

		this.setHtml(r);
	}

});