function ProjectTitle({ image, title, subTitle }) {
  return (
    <button className="w-[25vw] h-[10vh] flex flex-row rounded-2xl border isolate aspect-video bg-white/10 shadow-lg ring-1 ring-black/5 backdrop-blur-lg ">
      <div className="w-1/4 h-[10vh] flex justify-center items-center">
        <img className="w-[6vh] h-[6vh] rounded-2xl" src={image || null} />
      </div>
      <div className="w-3/4 h-[10vh] flex flex-col justify-center py-4">
        <div className="w-full h-fit text-stone-100 rounded-2xl flex font-bold">
          {title}
        </div>
        <div className="w-full h-full text-stone-100 rounded-2xl flex">
          {subTitle}
        </div>
      </div>
    </button>
  );
}

export default ProjectTitle;
